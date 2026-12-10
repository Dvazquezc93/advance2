const express = require('express')
const routerCursos = express.Router()
const conexion = require('../DB/db.js')

routerCursos.use(express.json())


routerCursos.get('/', (req,res)=>{

    conexion.query("SELECT * FROM cursos").then(rows=> {
       res.send(rows)
        })
        .catch(err=> {
        console.error(err)
        res.status(500).send("Error en el servidor")
    })
})
routerCursos.get('/id/:id',(req, res)=>{
    conexion.query('SELECT * FROM cursos WHere id =?',[req.params.id])
    .then(rows=>{
        if (rows.length ===0)  return res.status(404).send('Curso no encontrado')
        res.send(rows[0])
        
       
    })
    .catch(err=>{
        console.error(err)
        res.status(500).send('Error al buscar el curso')
    })
})
routerCursos.post('/', async(req, res)=>{
    try{
        const {id, categoria, titulo, lenguaje_tema, vistas, nivel} =req.body
        const result = await conexion.query(
            'INSERT INTO cursos VALUES(?,?,?,?,?,?)',
            [id, categoria, titulo, lenguaje_tema, vistas, nivel]
        )
        res.status(201).send({mensaje :'Curso insertado', id})
    }catch(err){
        console.error(err)
        res.status(500).send('Error al insertar curso')
    }
})

module.exports =routerCursos;