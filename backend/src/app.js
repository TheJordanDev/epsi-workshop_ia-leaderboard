require('dotenv').config();
const express = require('express');
const cors = require('cors');
const housesRouter = require('./routes/houses');
const eventsRouter = require('./routes/events');

const app = express();
app.use(cors());
app.use(express.json());

app.use('/houses', housesRouter);
app.use('/events', eventsRouter);

if (require.main === module) {
  const PORT = process.env.PORT || 4000;
  app.listen(PORT, () => console.log(`Backend running on ${PORT}`));
}

module.exports = app;
