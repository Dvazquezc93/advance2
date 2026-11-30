from demo import Emisor, EmisorBasico, DecoradorBasico, ConRegistro


class ConContador(DecoradorBasico):
    def __init__(self, interior:Emisor, registros:list[str]):
            super().__init__(interior)
            self.exitos = 0
            self.registros =registros
    def emitir(self, numero):
         try:
              resultado = super().emitir(numero)
              self.exitos+=1
              return resultado
         except ValueError:
              return "Fallo en la emision"

def main()->None:
    registros :list[str]=[]
    emisor = ConContador(ConRegistro[EmisorBasico(), registros])
    print(emisor.emitir("F-001"))
    print(registros)
    print(emisor.exitos)

if __name__ == "__main__":
    main()


