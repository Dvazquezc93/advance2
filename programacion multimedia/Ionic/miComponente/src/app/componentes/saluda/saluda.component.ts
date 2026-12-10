import { Component, Input, OnInit, EventEmitter, Output } from '@angular/core';

@Component({
  selector: 'app-saluda',
  templateUrl: './saluda.component.html',
  styleUrls: ['./saluda.component.scss'],
  standalone: false,
})
export class SaludaComponent  implements OnInit {
texto:string =""
propagarhold:string="Propagar"
mensaje:string =""
@Output() propagar =new EventEmitter<string>()
@Input('nombre') nombre:string|undefined;
  constructor() { }

  ngOnInit() {
    this.texto ="hola "+this.nombre
    
  }
  onPropagar(){
    this.propagar.emit(this.mensaje)
  }
}
