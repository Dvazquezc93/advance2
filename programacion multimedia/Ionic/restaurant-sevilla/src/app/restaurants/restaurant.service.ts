import { Injectable } from '@angular/core';
import { CartaBasica, restaurant } from './restaurant.model';


@Injectable({
    providedIn:'root'
})
export class RestaurantService {
    private restaurants:restaurant[]=[
    
  {
    "id": "1",
    "nombre": "Taberna Los Coloniales",
    "direccion": "C. Fernández y González, 36, Casco Antiguo, 41001 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "954 22 93 81",
    "imageURL": "https://th.bing.com/th/id/OIP.Kgs4f8YFB-UNV7gG88TJVgHaE7?w=264&h=180&c=7&r=0&o=7&pid=1.7&rm=3",
    "descripcion": "Clásica taberna de vigas de madera con terraza ubicada en pleno casco antiguo de Sevilla. Es muy popular por ofrecer tapas tradicionales sevillanas y raciones generosas a precios económicos en un ambiente animado y casual.",
    "cartaBasica": {
      "entrantes": [
        "Buñuelos de queso con mermelada de chile dulce",
        "Croquetas de espinacas y champiñones",
        "Berenjenas con salsa de la casa"
      ],
      "platosPrincipales": [
        "Pechugas de pollo con salsa de almendras",
        "Tablas variadas de tapas"
      ],
      "postres": [
        "Tarta de queso estilo español"
      ]
    },
    "comments": [
      "Los mejores buñuelos de queso del mundo.",
      "Las mejores pechugas con salsa de almendras y tablas de tapas del centro.",
      "Raciones muy generosas a precios increíbles, aunque siempre toca esperar mesa."
    ]
  },
  {
    "id": "2",
    "nombre": "Taberna La Niña de Enrique",
    "direccion": "C. Tharsis, 5, 41008 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "955 54 39 78",
    "imageURL": "https://tse1.mm.bing.net/th/id/OIP.rcJnJeOLVikDD70vdmPmjgHaFj?r=0&rs=1&pid=ImgDetMain&o=7&rm=3",
    "descripcion": "Auténtico bar de barrio en la zona de Arroyo caracterizado por un ambiente familiar, trato cercano, terraza exterior y cerveza muy fría.",
    "cartaBasica": {
      "entrantes": [
        "Chacinas",
        "Aliños tradicionales",
        "Tapas frías de barra"
      ],
      "platosPrincipales": [
        "Montaditos variados",
        "Guisos caseros del día"
      ],
      "postres": [
        "Selección básica de postres caseros"
      ]
    },
    "comments": [
      "Auténtico bar de barrio con montaditos espectaculares y guisos caseros.",
      "Ambiente inmejorable en la zona de Arroyo, cerveza fría de diez y trato cercano."
    ]
  },
  {
    "id": "3",
    "nombre": "Café-Bar El Barrio",
    "direccion": "C. Samaniego, 2, 41008 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "954 94 36 51",
    "imageURL": "https://dynamic-media-cdn.tripadvisor.com/media/photo-o/2c/1e/bf/bd/caption.jpg?w=1100&h=1100&s=1",
    "descripcion": "Establecimiento clásico de barrio con terraza y ambiente cofrade que funciona desde primera hora de la mañana para desayunos hasta la noche para el tapeo informal.",
    "cartaBasica": {
      "entrantes": [
        "Tostadas de desayuno",
        "Chacinas",
        "Tapas frías tradicionales"
      ],
      "platosPrincipales": [
        "Tapas calientes sevillanas",
        "Montaditos",
        "Raciones para compartir"
      ],
      "postres": [
        "Dulces y postres tradicionales"
      ]
    },
    "comments": [
      "Punto de encuentro clásico junto a la parroquia, perfecto para terracear.",
      "Tapas tradicionales sevillanas, buen café de desayuno y ambiente cofrade."
    ]
  },
  {
    "id": "4",
    "nombre": "Cervecería Adrián",
    "direccion": "Av. de Llanes, 4, 41008 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "954 35 12 40",
    "imageURL": "https://th.bing.com/th/id/OIP.n02RyupBN0UsHMTctAfC7wHaHa?w=183&h=183&c=7&r=0&o=7&pid=1.7&rm=3",
    "descripcion": "Cervecería tradicional muy concurrida y con terraza agradable, reconocida por servir cerveza tirada a punto de nieve y especializarse en productos del mar.",
    "cartaBasica": {
      "entrantes": [
        "Aliños de marisco",
        "Gambas y langostinos",
        "Marisco cocido o a la plancha"
      ],
      "platosPrincipales": [
        "Pescaíto frito variado (chocos, adobo, boquerones, puntillitas)"
      ],
      "postres": [
        "Postres habituales de cervecería"
      ]
    },
    "comments": [
      "El marisco y el pescaíto frito salen siempre en su punto perfecto.",
      "Cerveza tirada impecable a punto de nieve y una terraza muy agradable."
    ]
  },
  {
    "id": "5",
    "nombre": "Shibuya Urban Sushi",
    "direccion": "C. Albareda, 10, Casco Antiguo, 41001 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "954 03 50 30",
    "imageURL": "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=800&q=80",
    "descripcion": "Restaurante de cocina japonesa contemporánea ubicado en el centro de Sevilla, con decoración de estilo moderno e industrial con detalles en madera y amplia oferta vegetariana y vegana.",
    "cartaBasica": {
      "entrantes": [
        "Edamame",
        "Gyozas",
        "Baos",
        "Ensaladas japonesas"
      ],
      "platosPrincipales": [
        "Sushi rolls (maki flameado)",
        "Nigiris y sashimi",
        "Ramen y platos calientes orientales"
      ],
      "postres": [
        "Tarta de chocolate",
        "Tarta de queso esponjosa estilo japonés"
      ]
    },
    "comments": [
      "Excelente sushi y ramen tradicional en pleno centro de Sevilla.",
      "Local acogedor con ambientación japonesa muy cuidada y trato impecable."
    ]
  },
  {
    "id": "6",
    "nombre": "Danbam Korean bar",
    "direccion": "C. Julio César, 10, Casco Antiguo, 41001 Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "633 46 19 16",
    "imageURL": "https://images.unsplash.com/photo-1498654896293-37aacf113fd9?w=800&q=80",
    "descripcion": "Restaurante especializado en gastronomía coreana auténtica situado junto a Plaza de Armas, valorado por sus raciones abundantes y buena relación calidad-precio.",
    "cartaBasica": {
      "entrantes": [
        "Kimchi casero",
        "Entrantes tradicionales coreanos"
      ],
      "platosPrincipales": [
        "Bibimbap",
        "Bulgogi"
      ],
      "postres": [
        "Postres de inspiración asiática"
      ]
    },
    "comments": [
      "Comida coreana 100% auténtica: bibimbap, kimchi casero y bulgogi riquísimos.",
      "Muy cerca de Plaza de Armas, platos abundantes y una relación calidad-precio genial."
    ]
  },
  {
    "id": "7",
    "nombre": "Cocomá Noodle Bar",
    "direccion": "C. Albaicín, 2A, Loc 5, 41930 Bormujos, Sevilla",
    "numeroTenedores": "1 tenedor",
    "telefono": "854 71 00 54",
    "imageURL": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRPXB-o7Y5tzkJ4dLcO-rb7U7A3OKotAzvqkk7UN1WZfg&s=10",
    "descripcion": "Restaurante situado en Bormujos con una propuesta gastronómica moderna y cuidada de fusión asiática y tapas elaboradas, ideal para cenas tranquilas y con opciones vegetarianas y veganas.",
    "cartaBasica": {
      "entrantes": [
        "Tapas elaboradas de inspiración asiática",
        "Entrantes para compartir"
      ],
      "platosPrincipales": [
        "Platos de noodles salteados",
        "Currys y especialidades orientales"
      ],
      "postres": [
        "Postres caseros"
      ]
    },
    "comments": [
      "Propuesta gastronómica moderna y cuidada en Bormujos, ideal para cenas tranquilas.",
      "Gran carta de tapas elaboradas, postres caseros y un servicio atento y rápido."
    ]
  }


]
    constructor() {}

    getRestaurants() {
        return[...this.restaurants]
    }

    getRestaurant(restaurantID:string|null) {
        return{
            ...this.restaurants.find(r=> r.id===restaurantID)
        }
    }
    
    addRestaurant(nombre:string,
       imageURL:string,
        direccion:string, 
        numeroTenedores:string,
      telefono:string,
       descripcion:string,
       cartaBasica:CartaBasica,
    ) {
        this.restaurants.push({
            nombre,
            imageURL,
            direccion,
           numeroTenedores,
            telefono,
            descripcion,
            cartaBasica,
            comments:[],
            id: (this.restaurants.length+1).toString()
        })
    }

    deleteRestaurant(restaurantID :string|undefined) {
        this.restaurants = this.restaurants.filter(r => r.id !== restaurantID);
    }
}
