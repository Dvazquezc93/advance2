const express = require('express')
const{bomberos}= require('../Datos/bomberos.js')
const routerBomberos =express.Router();
/**
 * GET /api/bomberos
 * devuelve el listado completo  de los bomberos
 */

routerBomberos.get('/',(req, res)=>{
    res.send(JSON.stringify(bomberos))
})
/**
 * GET /api/bomberos/id/:id
 * devuelve el bombero con el id indicado
 */

routerBomberos.get('/id/:id',(req,res)=>{
   
    const id = req.params.id
    
    const resultados = bomberos.filter(bomberos => bomberos.id == id)
   
    if(resultados.length===0){
        return res.status(404).send("no se encontraron bomberos con ese id "+id)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})

/**
 * GET /api/bomberos/cuartel/:cuartel
 * devuelve los bomberos que estan en ese cuartel llamado por parametros
 */

routerBomberos.get('/cuartel/:cuartel',(req,res)=>{
   
    const cuartel = req.params.cuartel
    
    const resultados = bomberos.filter(bomberos => bomberos.cuartel.toUpperCase() == cuartel.toUpperCase())
   
    if(resultados.length===0){
        return res.status(404).send("no se encontraron bomberos con ese cuartel "+cuartel)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})

/**
 * GET /api/bomberos/cuartel/:cuartel/orden?orden=edad_as
 * devuelve los bomberos que estan en ese cuartel llamado por parametros y ordenados ascendentes y
 *  descendentes segun parametro
 */
routerBomberos.get('/cuartel/:cuartel/orden',(req,res)=>{
    // Lee ambos parámetros de la URL.
     const cuartel = req.params.cuartel
    const ordenar =req.query.orden
    
 
    const resultados = bomberos.filter(bomberos => bomberos.cuartel.toUpperCase() == cuartel.toUpperCase())
   
    if(resultados.length==0){
        return res.status(404).send("no se encontraron curso de "+lenguaje)
    }
   
    if(ordenar.toUpperCase() =='EDAD_ASC'){
        return res.send(JSON.stringify(resultados.sort((a,b)=> a.edad - b.edad)))
    }
    else if(ordenar.toUpperCase() =='EDAD_DESC'){
        return res.send(JSON.stringify(resultados.sort((a,b)=>b.edad - a.edad)))
    }
    else{
         return res.status(400).send("parametro de orden no valido " +ordenar)
    }
    
     res.send(JSON.stringify(resultados))
   
})

/**
 *
GET /api/bomberos/cuartel/:cuartel/estado/:estado
 * devuelve los bomberos que estan en ese cuartel y estado llamado por parametros 
 *  
 */
routerBomberos.get('/cuartel/:cuartel/estado/:estado',(req,res)=>{
   
    const cuartel = req.params.cuartel
    const estado = req.params.estado
    if(!estado.toUpperCase()=="BAJA"||!estado.toUpperCase()=="ACTIVO"){
    return res.status(400).send("ese estado es erroneo "+estado)
    }
    const resultados = bomberos.filter(bomberos => bomberos.cuartel.toUpperCase() == cuartel.toUpperCase() &&bomberos.estado.toUpperCase() ==estado.toUpperCase())
   
    if(resultados.length===0){
        return res.status(404).send("no se encontraron bomberos con ese cuartel "+cuartel+"o ese estado"+estado)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})

/**
 *
    GET /api/bomberos/cuartel/rango/:rango
 * devuelve los bomberos que estan en ese rango llamado por parametros 
 *  
 */
routerBomberos.get('/rango/:rango',(req,res)=>{
   
    const rango = req.params.rango
    
    const resultados = bomberos.filter(bomberos => bomberos.rango.toLocaleUpperCase() == rango.toUpperCase())
   
    if(resultados.length===0){
        return res.status(404).send("no se encontraron bomberos con ese rango "+rango)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})
/**
 *
GET /api/bomberos/especialización?tipo=Rescate en altura
 * devuelve los bomberos que estan en ese tipo llamado por parametros 
 *  
 */

routerBomberos.get('/especializacion',(req,res)=>{
   
    const tipo = req.query.tipo
    if(tipo==undefined){
    return res.status(400).send("No se ha enviado tipo")
    }
    const resultados = bomberos.filter(bomberos => bomberos.especializacion.toUpperCase() == tipo.toUpperCase())
   
    if(resultados.length==0){
        return res.status(404).send("no se encontraron bomberos con ese tipo "+tipo)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})
/**
 *
GET /api/bomberos/especialización/:anios
 * devuelve los bomberos con ese año de servicio llamado por query
 *  
 */

routerBomberos.get('/experiencia',(req,res)=>{
   
    const anios = req.query.anios

    if(!anios||isNaN(Number(anios))){
    return res.status(400).send("No se ha enviado el numero del año " +anios)
    }
    const resultados = bomberos.filter(bomberos => bomberos.anios_servicio == parseInt(anios))
   
    if(resultados.length==0){
        return res.status(404).send("no se encontraron bomberos con ese anio "+anios)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultados))
})
/**
 *
    GET /api/bomberos/id/:id/turnos
 * devuelve el turno del bombero  llamado por parametro
 *  
 */

routerBomberos.get('/id/:id/turnos',(req,res)=>{
   
    const id = req.params.id
    const resultados = bomberos.filter(bomberos => bomberos.id ==id)
   
    if(resultados.length==0){
        return res.status(404).send("no se encontro bombero con ese id "+id)
    }
    const resultado2 = resultados.map(turnos=> turnos.turnos);
    if (resultado2.length==0) {
        return res.status(404).send("no se encontro turno del bomberos con ese id "+id)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultado2))
})
/**
 *
    GET /api/bomberos/id/:id/vacaciones
 * devuelve el turno del bombero  llamado por parametro
 *  
 */
routerBomberos.get('/id/:id/vacaciones',(req,res)=>{
   
    const id = req.params.id
    const resultados = bomberos.filter(bomberos => bomberos.id ==id)
   
    if(resultados.length==0){
        return res.status(404).send("no se encontro bombero con ese id "+id)
    }
    const resultado2 = resultados.map(turnos=> turnos.vacaciones);
    if (resultado2.length==0) {
        return res.status(404).send("no se encontro vacaciones de ese bombero con ese id "+id)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultado2))
})
/**
 *
    GET /api/bomberos//api/bomberos/id/:id/ultima-intervencion
 * devuelve ultima intervencion del bombero  llamado por parametro
 *  
 */
routerBomberos.get('/id/:id/ultima-intervencion',(req,res)=>{
   
    const id = req.params.id
    const resultados = bomberos.filter(bomberos => bomberos.id ==id)
   
    if(resultados.length==0){
        return res.status(404).send("no se encontro bombero con ese id "+id)
    }
    const resultado2 = resultados.map(turnos=> turnos.ultima_intervencion);
    if (resultado2.length==0) {
        return res.status(404).send("no se encontro ultima intervencion de ese bombero con ese id "+id)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultado2))
})
/**
 *
    GET /api/bomberos/busqueda?cuartel=ParqueCentral&estado=Activo&orden=edad_desc
 * devuelve todos los bomberos con el cuartel y el estado  llamado por query y en diferentes ordenes
 *  
 */
routerBomberos.get('/api/bomberos/busqueda',(req,res)=>{
   
    const cuartel = req.query.cuartel
    const estado = req.query.estado
    const orden =req.query.orden
    
 
    const resultados = bomberos.filter(bomberos => bomberos.cuartel.toUpperCase() == cuartel.toUpperCase() &&bomberos.estado.toUpperCase()==estado.toUpperCase())
   
    if(resultados.length==0){
        return res.status(404).send("no se encontraron cuarte de "+cuartel)
    }
   
    if(orden.toUpperCase() =='EDAD_ASC'){
        return res.send(JSON.stringify(resultados.sort((a,b)=> a.edad - b.edad)))
    }
    else if(orden.toUpperCase() =='EDAD_DESC'){
        return res.send(JSON.stringify(resultados.sort((a,b)=>b.edad - a.edad)))
    }
    else{
         return res.status(400).send("parametro de orden no valido " +orden)
    }
    // Devuelve los cursos que coinciden con el tema.
    res.send(JSON.stringify(resultado2))
})











module.exports =routerBomberos