import { Component } from '@angular/core';

@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  standalone: false,
})
export class HomePage {
  nombre:string ="Daniel"
  apellidos:string ="Vázquez Chinchilla"
  propagar:string =""
  usuarios: any=[
    {nombre:'Eduardo',
      edad:37
    },
    {nombre:'Pedro',
      edad:25
    },
    {nombre:'Francisco',
      edad:23
    },
    {nombre:'Carmen',
      edad:20
    },
  ]
  constructor() {}
 procesarPropagar(event:string){
    alert("Hola lo que has tecleado en el componente hijo es: "+event )
  }
  procesarPropagar2(event:string){

  this.propagar=event
  }
}
