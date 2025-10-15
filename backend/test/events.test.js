const request = require('supertest');
const app = require('../src/app');

describe('Events API', () => {
  it('GET /events should return all events', async () => {
    const res = await request(app).get('/events');
    expect(res.statusCode).toBe(200);
    expect(Array.isArray(res.body)).toBe(true);
  });

  it('POST /events should create an event', async () => {
    // Create a house first
    const house = await request(app)
      .post('/houses')
      .send({ name: 'EventHouse', color: '#111111', emblem: '🏠' });
    const res = await request(app)
      .post('/events')
      .send({ house_id: house.body.id, points: 10, description: 'Test event' });
    expect(res.statusCode).toBe(201);
    expect(res.body.points).toBe(10);
  });

  it('POST /events should return 400 if fields are missing', async () => {
    const res = await request(app)
      .post('/events')
      .send({ points: 10 });
    expect(res.statusCode).toBe(400);
  });

  it('DELETE /events/:id should delete an event', async () => {
    // Create a house and event first
    const house = await request(app)
      .post('/houses')
      .send({ name: 'DeleteEventHouse', color: '#222222', emblem: '🏠' });
    const event = await request(app)
      .post('/events')
      .send({ house_id: house.body.id, points: 5, description: 'To delete' });
    const res = await request(app).delete(`/events/${event.body.id}`);
    expect(res.statusCode).toBe(204);
  });

  it('DELETE /events/:id should return 404 for non-existent event', async () => {
    const res = await request(app).delete('/events/999999');
    expect(res.statusCode).toBe(404);
  });
});
