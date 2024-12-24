var fs = require('fs')

var req = '{script: \"up 5\"}'

const moduleContent = `export default ${req};`

console.log(moduleContent)

const tempFile = `filename.mjs`

fs.writeFileSync(tempFile, moduleContent, 'utf8')

console.log("before import")

const dynamicModule = import(tempFile)

console.log(dynamicModule.default)

// console.log("Listening to port 3000");
