const express = require("express");
const fs = require("fs");
const swaggerUi = require("swagger-ui-express");
const YAML = require("yamljs");
const SwaggerDocument = YAML.load('./swagger.yaml');

const app = express();
const port = 3000;


app.use(express.json());
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(SwaggerDocument));

const DATA_FILE = './data.json';

class Dogadjaj {
  constructor(organizer, date, time, description, address,category) {
    this.organizator = organizer;
    this.datum = date;
    this.vreme = time;
    this.opis = description;
    this.adresa = address;
    this.kategorija = category
  }
}

const readData = () => {
  try {
    const data = fs.readFileSync(DATA_FILE, 'utf-8');
    return JSON.parse(data);
  } catch (error) {
    console.error('Error reading data file:', error);
    return [];
  }
};

const writeData = (data) => {
  try {
    fs.writeFileSync(DATA_FILE, JSON.stringify(data, null, 2));
  } catch (error) {
    console.error('Error writing data file:', error);
  }
};

app.get('/items', (req, res) => {
  const items = readData();
  res.json(items);
});

app.get('/items/:id', (req, res) => {
  const items = readData();
  const item = items.find((i) => i.id === req.params.id);
  if (!item) {
    return res.status(404).json({ message: 'Item not found' });
  }
  res.json(item);
});

app.post('/items', (req, res) => {
  const items = readData();
  const { name, email, password, dogadjaji } = req.body;
  const newItem = {
    id: `${items.length + 1}`,
    name,
    email,
    password,
    dogadjaji: dogadjaji.map(d => new Dogadjaj(d.organizator, d.datum, d.vreme, d.opis, d.adresa,d.kategorija)),
  };
  items.push(newItem);
  writeData(items);
  res.status(201).json(newItem);
});

app.put('/items/:id', (req, res) => {
  const items = readData();
  const item = items.find((i) => i.id === req.params.id);
  if (!item) {
    return res.status(404).json({ message: 'Item not found' });
  }
  Object.assign(item, req.body);
  writeData(items);
  res.json(item);
});

app.delete('/items/:id', (req, res) => {
  const items = readData();
  const index = items.findIndex((i) => i.id === req.params.id);
  if (index === -1) {
    return res.status(404).json({ message: 'Item not found' });
  }
  items.splice(index, 1);
  writeData(items);
  res.status(204).send();
});

app.listen(port, () => {
  console.log(`Example app listening at http://localhost:${port}`);
});
