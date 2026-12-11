let bomberos =[
  {
    "id": "1",
    "nombre": "Carlos Pérez Gómez",
    "edad": 38,
    "rango": "Sargento",
    "foto": "assets/imagenes/bombero.png",
    "telefono": "678123456",
    "email": "carlos.perez@bomberosciudad.es",
    "cuartel": "Parque Central",
    "especializacion": "Rescate en altura",
    "anios_servicio": 15,
    "turnos": [
      { "semana": "2025-11-03", "turno": "Mañana" },
      { "semana": "2025-11-10", "turno": "Noche" },
      { "semana": "2025-11-17", "turno": "Descanso" }
    ],
    "vacaciones": [
      { "inicio": "2025-07-10", "fin": "2025-07-25" },
      { "inicio": "2025-12-20", "fin": "2026-01-02" }
    ],
    "estado": "Activo",
    "ultima_intervencion": {
      "fecha": "2025-10-28",
      "descripcion": "Rescate de persona en edificio de 10 plantas"
    }
  },
  {
    "id": "2",
    "nombre": "Lucía Martínez Ruiz",
    "edad": 29,
    "rango": "Cabo",
    "foto": "assets/imagenes/bombera.png",
    "telefono": "612987654",
    "email": "lucia.martinez@bomberosciudad.es",
    "cuartel": "Parque Norte",
    "especializacion": "Incendios forestales",
    "anios_servicio": 6,
    "turnos": [
      { "semana": "2025-11-03", "turno": "Tarde" },
      { "semana": "2025-11-10", "turno": "Mañana" },
      { "semana": "2025-11-17", "turno": "Noche" }
    ],
    "vacaciones": [
      { "inicio": "2025-08-01", "fin": "2025-08-20" }
    ],
    "estado": "Activo",
    "ultima_intervencion": {
      "fecha": "2025-11-02",
      "descripcion": "Extinción de incendio forestal en el monte San Pedro"
    }
  },
  {
    "id": "3",
    "nombre": "Javier López Sánchez",
    "edad": 45,
    "rango": "Teniente",
    "foto": "assets/imagenes/bombero.png",
    "telefono": "699222333",
    "email": "javier.lopez@bomberosciudad.es",
    "cuartel": "Parque Sur",
    "especializacion": "Materiales peligrosos",
    "anios_servicio": 22,
    "turnos": [
      { "semana": "2025-11-03", "turno": "Descanso" },
      { "semana": "2025-11-10", "turno": "Mañana" },
      { "semana": "2025-11-17", "turno": "Tarde" }
    ],
    "vacaciones": [
      { "inicio": "2025-09-10", "fin": "2025-09-25" }
    ],
    "estado": "Activo",
    "ultima_intervencion": {
      "fecha": "2025-10-15",
      "descripcion": "Fuga química en nave industrial"
    }
  },
  {
    "id": "4",
    "nombre": "Marta Gómez López",
    "edad": 34,
    "rango": "Bombera",
    "foto": "assets/imagenes/bombera.png",
    "telefono": "633112244",
    "email": "marta.gomez@bomberosciudad.es",
    "cuartel": "Parque Este",
    "especializacion": "Atención sanitaria de emergencia",
    "anios_servicio": 10,
    "turnos": [
      { "semana": "2025-11-03", "turno": "Noche" },
      { "semana": "2025-11-10", "turno": "Tarde" },
      { "semana": "2025-11-17", "turno": "Mañana" }
    ],
    "vacaciones": [
      { "inicio": "2025-06-15", "fin": "2025-06-30" }
    ],
    "estado": "Activo",
    "ultima_intervencion": {
      "fecha": "2025-11-05",
      "descripcion": "Atención a múltiples heridos en accidente de tráfico"
    }
  },
  {
    "id": "5",
    "nombre": "Antonio Ruiz Fernández",
    "edad": 51,
    "rango": "Capitán",
    "foto": "assets/imagenes/bombero.png",
    "telefono": "677998877",
    "email": "antonio.ruiz@bomberosciudad.es",
    "cuartel": "Parque Central",
    "especializacion": "Coordinación de emergencias",
    "anios_servicio": 28,
    "turnos": [
    ],
    "vacaciones": [
      
    ],
    "estado": "Baja",
    "ultima_intervencion": {
      "fecha": "2025-10-30",
      "descripcion": "Coordinación de dispositivo por inundaciones"
    }
  }
]





module.exports.bomberos =bomberos;