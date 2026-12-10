from demo import Pedido,Aviso



def main():
    pedido = Pedido("F-001")
    correo = Aviso("correo")
    pantalla = Aviso("pantalla")
    pedido.suscribir(correo)
    pedido.suscribir(pantalla)
    pedido.confirmar()
    print(correo.recibidos)
    print(pantalla.recibidos)

if __name__ =="__main__":
    main()