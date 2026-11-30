import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';

@Component({
  selector: 'app-cabecera',
  templateUrl: './cabecera.component.html',
  styleUrls: ['./cabecera.component.scss'],
  standalone: false,
})
export class CabeceraComponent  implements OnInit {
  propagarhold:String="Propagar"
  texto:string =""
  mensaje:string =""
  @Output() propagar =new EventEmitter<string>()
 @Input("nombre") nombre:string|undefined
  @Input("apellidos") apellidos:string|undefined
  constructor() { }

  ngOnInit() {
    this.texto =this.nombre+ " "+this.apellidos
  }
  onPropagar(){
    this.propagar.emit(this.mensaje)
   
  }
}
