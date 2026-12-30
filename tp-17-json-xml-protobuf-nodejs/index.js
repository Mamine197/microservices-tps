const fs = require('fs');
const convert = require('xml-js');
const protobuf = require('protobufjs');

const root = protobuf.loadSync('employee.proto');
const EmployeeList = root.lookupType('Employees');

const employees = [
  { id: 1, name: 'Ali', salary: 9000 },
  { id: 2, name: 'Kamal', salary: 22000 },
  { id: 3, name: 'Amal', salary: 23000 }
];

const jsonObject = { employee: employees };

// ---------- JSON ----------
console.time('JSON encode');
const jsonData = JSON.stringify(jsonObject);
console.timeEnd('JSON encode');

console.time('JSON decode');
const jsonDecoded = JSON.parse(jsonData);
console.timeEnd('JSON decode');

// ---------- XML ----------
const xmlOptions = { compact: true, ignoreComment: true, spaces: 0 };
console.time('XML encode');
const xmlData = '<root>\n' + convert.json2xml(jsonObject, xmlOptions) + '\n</root>';
console.timeEnd('XML encode');

console.time('XML decode');
const xmlDecoded = JSON.parse(convert.xml2json(xmlData, { compact: true, spaces: 0 }));
console.timeEnd('XML decode');

// ---------- Protobuf ----------
const errMsg = EmployeeList.verify(jsonObject);
if (errMsg) throw Error(errMsg);

console.time('Protobuf encode');
const message = EmployeeList.create(jsonObject);
const buffer = EmployeeList.encode(message).finish();
console.timeEnd('Protobuf encode');

console.time('Protobuf decode');
const decodedMessage = EmployeeList.decode(buffer);
const protoDecoded = EmployeeList.toObject(decodedMessage);
console.timeEnd('Protobuf decode');

fs.writeFileSync('data.json', jsonData);
fs.writeFileSync('data.xml', xmlData);
fs.writeFileSync('data.proto', buffer);

console.log(`Taille JSON     : ${fs.statSync('data.json').size} octets`);
console.log(`Taille XML      : ${fs.statSync('data.xml').size} octets`);
console.log(`Taille Protobuf : ${fs.statSync('data.proto').size} octets`);
