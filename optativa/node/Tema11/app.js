const express = require('express')
const pool = require('./DB/db')
const app = express();

const routerCursos = require('./Routers/RouterCursos.js')
app.use('/api/cursos', routerCursos)

app.get('/',(req,res)=>{
    res.send('Escuchando servidor de Cursos...')
})




const PUERTO = process.env.PORT ||3000


app.listen(PUERTO,()=>{
    console.log("El servidor esta escuchando en el puerto "+ PUERTO)
})