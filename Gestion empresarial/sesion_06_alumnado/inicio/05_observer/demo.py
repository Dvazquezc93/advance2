from abc import ABC, abstractmethod
from dataclasses import dataclass

@dataclass(frozen=True):
class PedidoObservado:
    numero: str

class Observador(ABC):
    @abstractmethod
    def actualizar(self, evento:PedidoObservado)->None:
        pass

class Aviso(Observador):
    def __init__(self,canal:str):
        self.canal =canal
        self.recibidos: list[str]=[]

    def actualizar(self, evento):
        self.recibidos.append(f"{self.canal} : {evento.numero}")

class Pedido: 
    def __init__(self, numero:str):
        self.numero =numero
        self.confirmado = False
        self.observadores: list[Observador]=[]

    def suscribir(self, observador: Observador)->None:
        if observador not in self.observadores:
            self.observadores.append(observador)
    def desuscribirse(self,observador: Observador)->None:
        self.observadores.remove(observador)
    def confirmar(self)->None:
        if self.confirmado:
            raise ValueError("El pedido ya ha sido confirmado")
        self.confirmado= True
        evento =PedidoObservado(self.numero)
        for observador in tuple(self.observadores):
            observador.actualizar(evento)