const express = require('express')


const app = express()
const routerBomberos = require('./Routers/routerBomberos.js')
app.use("/api/bomberos", routerBomberos)

app.get('/',(req,res)=>{
    res.send('Mi primer servidor bomberos.')
})





const puerto = process.env.PORT || 3000

// Arranca el servidor y registra en consola el puerto utilizado.
app.listen( puerto , ()=>{
    console.log ('El servidor esta escuchando en el puerto '+puerto)
})