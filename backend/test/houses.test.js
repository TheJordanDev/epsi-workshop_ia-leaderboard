const request = require('supertest');
const app = require('../src/app');

describe('Houses API', () => {
  it('GET /houses should return all houses', async () => {
    const res = await request(app).get('/houses');
    expect(res.statusCode).toBe(200);
    expect(Array.isArray(res.body)).toBe(true);
  });

  it('GET /houses/:id should return a specific house', async () => {
    const create = await request(app)
      .post('/houses')
      .send({ name: 'GetTest', color: '#123456', emblem: '🏠' });
    const res = await request(app).get(`/houses/${create.body.id}`);
    expect(res.statusCode).toBe(200);
    expect(res.body.name).toBe('GetTest');
  });

  it('GET /houses/:id should return 404 for non-existent house', async () => {
    const res = await request(app).get('/houses/999999');
    expect(res.statusCode).toBe(404);
  });

  it('GET /houses/:id/events should return events for a house', async () => {
    const create = await request(app)
      .post('/houses')
      .send({ name: 'EventsTest', color: '#654321', emblem: '🏚️' });
    const res = await request(app).get(`/houses/${create.body.id}/events`);
    expect(res.statusCode).toBe(200);
    expect(Array.isArray(res.body)).toBe(true);
  });

  it('POST /houses should create a house', async () => {
    const res = await request(app)
      .post('/houses')
      .send({ name: 'TestHouse', color: '#123456', emblem: '🏠' });
    expect(res.statusCode).toBe(201);
    expect(res.body.name).toBe('TestHouse');
  });

  it('POST /houses should return 400 if fields are missing', async () => {
    const res = await request(app)
      .post('/houses')
      .send({ name: 'Incomplete' });
    expect(res.statusCode).toBe(400);
  });

  it('PUT /houses/:id should update a house', async () => {
    const create = await request(app)
      .post('/houses')
      .send({ name: 'ToUpdate', color: '#654321', emblem: '🏚️' });
    const id = create.body.id;
    const res = await request(app)
      .put(`/houses/${id}`)
      .send({ name: 'Updated', color: '#abcdef', emblem: '🏡' });
    expect(res.statusCode).toBe(200);
    expect(res.body.name).toBe('Updated');
  });

  it('PUT /houses/:id should return 400 if fields are missing', async () => {
    const create = await request(app)
      .post('/houses')
      .send({ name: 'ToUpdate2', color: '#111111', emblem: '🏠' });
    const res = await request(app)
      .put(`/houses/${create.body.id}`)
      .send({ name: 'Incomplete' });
    expect(res.statusCode).toBe(400);
  });

  it('PUT /houses/:id should return 404 for non-existent house', async () => {
    const res = await request(app)
      .put('/houses/999999')
      .send({ name: 'Ghost', color: '#000000', emblem: '👻' });
    expect(res.statusCode).toBe(404);
  });

  it('DELETE /houses/:id should delete a house', async () => {
    const create = await request(app)
      .post('/houses')
      .send({ name: 'ToDelete', color: '#000000', emblem: '🏚️' });
    const id = create.body.id;
    const res = await request(app).delete(`/houses/${id}`);
    expect(res.statusCode).toBe(204);
  });

  it('DELETE /houses/:id should return 404 for non-existent house', async () => {
    const res = await request(app).delete('/houses/999999');
    expect(res.statusCode).toBe(404);
  });
});
