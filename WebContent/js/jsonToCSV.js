
function jsonToCSV(objArray, delimiter = ',') {
  const array = typeof objArray != 'object' ? JSON.parse(objArray) : objArray;
  let str = '';

  let row = "";
  for (let index in objArray[0]) {
      row += index + delimiter;
  }
  row = row.slice(0, -1);
  str += row + '\r\n';

  for (let i = 0; i < array.length; i++) {
      let line = '';
      for (let index in array[i]) {
          if (line !== '') line += delimiter

          line += array[i][index];
      }

      str += line + '\r\n';
  }

  return str;
}