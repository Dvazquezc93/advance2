import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { RestaurantService } from '../restaurant.service';
import { restaurant } from '../restaurant.model';
import { Router } from '@angular/router';
import { AlertController } from '@ionic/angular/lazy';

@Component({
  selector: 'app-restaurant-detail',
  templateUrl: './restaurant-detail.page.html',
  styleUrls: ['./restaurant-detail.page.scss'],
  standalone: false,
})
export class RestaurantDetailPage implements OnInit {
  readonly fallbackImageURL = 'https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=800&q=80';

  restaurant: restaurant = {
    id: '',
    nombre: '',
    direccion: '',
    numeroTenedores: '',
    imageURL: '',
    telefono: '',
    descripcion: '',
    cartaBasica: { entrantes: [], platosPrincipales: [], postres: [] },
    comments: []
  };
  constructor(
    private activatedRouted: ActivatedRoute, 
    private restaurantService: RestaurantService, 
    private router: Router,
    private alertCtrl: AlertController
  ) { }

  ngOnInit() {
    this.activatedRouted.paramMap.subscribe(paraMap => {
      const recipeId = paraMap.get('restaurantID');
      const found = this.restaurantService.getRestaurant(recipeId);
      if (!found || !found.id) {
        this.router.navigate(['/restaurants']);
        return;
      }
      this.restaurant = found;
    });
  }

  onImageError(event: Event) {
    const image = event.currentTarget as HTMLElement;
    if (image.getAttribute('src') !== this.fallbackImageURL) {
      image.setAttribute('src', this.fallbackImageURL);
    }
  }

async deletePlace() {
  const element = await this.alertCtrl.create(
     {
        header:'¿Estas seguro de eliminar este restaurante',
        message: 'ten cuidado',
        buttons:[{
          text:'Cancelar',
          role:'cancel'
        },{
          text:'Borrar',
          handler:()=>{
           this.restaurantService.deleteRestaurant(this.restaurant.id);
            this.router.navigate(['/restaurants'])
          }
        }
      ]
    }
  )
  await element.present()
}
}
