const express = require('express');
const { getAllHouses, getHouse, createHouse, updateHouse, deleteHouse } = require('../models/house');


const { getEventsByHouse } = require('../models/event');
const router = express.Router();

router.get('/', async (req, res) => {
  res.json(await getAllHouses());
});

router.get('/:id', async (req, res) => {
  const house = await getHouse(req.params.id);
  if (!house) return res.status(404).json({ error: 'House not found' });
  res.json(house);
});

router.get('/:id/events', async (req, res) => {
  res.json(await getEventsByHouse(req.params.id));
});

router.post('/', async (req, res) => {
  const { name, emblem, color } = req.body;
  if (!name || !emblem || !color) {
    return res.status(400).json({ error: 'Champs manquants' });
  }
  try {
    const house = await createHouse(name, emblem, color);
    res.status(201).json(house);
  } catch (e) {
    res.status(500).json({ error: e.message });
  }
});

// Modifier une maison
router.put('/:id', async (req, res) => {
  const { name, emblem, color } = req.body;
  if (!name || !emblem || !color) {
    return res.status(400).json({ error: 'Champs manquants' });
  }
  try {
    const house = await updateHouse(req.params.id, name, emblem, color);
    if (!house) return res.status(404).json({ error: 'House not found' });
    res.json(house);
  } catch (e) {
    res.status(500).json({ error: e.message });
  }
});

// Supprimer une maison
router.delete('/:id', async (req, res) => {
  try {
    const deleted = await deleteHouse(req.params.id);
    if (!deleted) return res.status(404).json({ error: 'House not found' });
    res.status(204).send();
  } catch (e) {
    res.status(500).json({ error: e.message });
  }
});

module.exports = router;
