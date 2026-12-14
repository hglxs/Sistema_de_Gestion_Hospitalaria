# PROYECTO FINAL • SISTEMA DE GESTIÓN HOSPITALARIA
## • Objetivo
Desarrollar una aplicación en Java que integre las estructuras de datos estudiadas durante el semestre para administrar las operaciones de un hospital: gestionar el registro de pacientes, las solicitudes de consultas médicas, la atención de urgencias y el historial de consultas realizadas, organizando la información y atendiendo a los pacientes según sus necesidades y prioridad.

## • Estructura
~~~
TercerSemestre/
├── README.md
└── src/
    └── main/
        └── java/
            ├── com/
            │   └── hospital/
            │       └── Main.java
            ├── exceptions/
            │   └── UdelpException.java
            ├── list/
            │   ├── ArrayList.java
            │   ├── DoubleLinkedList.java
            │   └── LinkedList.java
            ├── model/
            │   ├── Hospital.java
            │   └── Paciente.java
            ├── nodos/
            │   ├── DobleNodo.java   
            │   ├── Nodo.java        
            │   ├── NodoBinary.java  
            │   └── NodoPriority.java
            ├── queue/
            │   ├── Queue.java       
            │   ├── QueueCircular.jav
            │   └── QueuePriority.java
            ├── sorts/
            │   ├── InsertionSort.java
            │   └── SelectionSort.java
            ├── stack/
            │   ├── ArrayStack.java
            │   └── Stack.java
            └── tree/
                └── BinarySearchTree.java
~~~

## • Diagrama UML
~~~mermaid
classDiagram
    direction TB

    namespace com_hospital {
        class Main {
            +Scanner sc
            +main() void
            +menuOpciones() void
            -opcionRegistrarPaciente(hospital: Hospital) void
            -opcionActualizarPaciente(hospital: Hospital) void
            -opcionEliminarPaciente(hospital: Hospital) void
            -opcionSolicitarConsultaGeneral(hospital: Hospital) void
            -opcionRegistrarUrgencia(hospital: Hospital) void
            -opcionAtenderConsultaGeneral(hospital: Hospital) void
            -opcionAtenderUrgencia(hospital: Hospital) void
            -opcionConsultarHistorial(hospital: Hospital) void
            -opcionBuscarExpediente(hospital: Hospital) void
            -opcionOrdenarPacientes(hospital: Hospital) void
            -opcionRecorridosArbol(hospital: Hospital) void
            -leerEntero(mensaje: String) int
            -menuPrioridades() int
            -menuEspecialidades() String
            -imprimirArregloPacientes(arreglo: Paciente[]) void
            -cargarDatosPrueba(hospital: Hospital) void
        }
    }

    namespace model {
        class Hospital {
            -DoubleLinkedList~Paciente~ doubleListHospital
            -Queue~Paciente~ queueHospital
            -QueuePriority~Paciente, Integer~ queuePriorityHospital
            -Stack~Paciente~ stackHospital
            -BinarySearchTree~Paciente~ treeHospital
            -int contadorId
            -int totalAtendidos
            -int urgenciasAlta
            -int urgenciasMedia
            -int urgenciasBaja
            +int[] IDS_INICIALES$
            +Hospital()
            +registrarPaciente(nombre: String, edad: int, motivo: String, especialidad: String, prioridad: int) Paciente
            +consultarPacientes() String
            +actualizarPaciente(id: int, nombre: String, edad: int, motivo: String, especialidad: String, prioridad: int) Paciente
            +eliminarPaciente(id: int) Paciente
            +solicitarConsultaGeneral(id: int) void
            +registrarUrgencia(id: int, prioridad: int) void
            +atenderConsultaGeneral() Paciente
            +atenderUrgencia() Paciente
            +mostrarPacientesEnEspera() String
            +consultarHistorial() String
            +consultarUltimaAtencion() Paciente
            +buscarExpediente(id: int) Paciente
            +ordenarPorEdadInsercion() Paciente[]
            +ordenarPorEdadSeleccion() Paciente[]
            +ordenarPorNombreInsercion() Paciente[]
            +ordenarPorNombreSeleccion() Paciente[]
            +recorridoPreOrder() String
            +recorridoInOrder() String
            +recorridoPostOrder() String
            +mostrarEstadisticas() String
            -obtenerArregloPacientes() Paciente[]
            -sinAcentos(texto: String) String
            -validarDuplicado(nombre: String, edad: int, idActual: int) void
            -validarDatosPaciente(...) void
            -validarPrioridad(prioridad: int) void
            -buscarIndiceEnLista(id: int) int
        }

        class Paciente {
            +int PRIORIDAD_ALTA$
            +int PRIORIDAD_MEDIA$
            +int PRIORIDAD_BAJA$
            +String ESTADO_REGISTRADO$
            +String ESTADO_ESPERANDO$
            +String ESTADO_ATENDIDO$
            -String nombre
            -int edad
            -int identificador
            -String motivo
            -String especialidad
            -int prioridad
            -String estado
            -int solPendientes
            +Paciente(nombre, edad, id, motivo, especialidad, prioridad, estado)
            +Paciente(identificador: int)
            +getPrioridadTexto() String
            +incrementarSolPendientes() void
            +decrementarSolPendientes() void
            +existenSolPendientes() boolean
            +copiar() Paciente
            +compareTo(otro: Paciente) int
            +equals(obj: Object) boolean
            +hashCode() int
            +toString() String
        }
    }

    namespace list {
        class DoubleLinkedList~T~ {
            -DobleNodo~T~ pointer
            -int size
            +isEmpty() boolean
            +size() int
            +get(index: int) T
            +set(index: int, element: T) T
            +add(object: T) void
            +add(object: T, index: int) void
            +remove(index: int) T
            +toString() String
            -getNodo(index: int) DobleNodo~T~
        }
    }

    namespace queue {
        class Queue~T~ {
            -Nodo~T~ front
            -Nodo~T~ rear
            -int size
            +isEmpty() boolean
            +size() int
            +enqueue(valor: T) void
            +dequeue() T
            +peek() T
            +toString() String
        }

        class QueuePriority~T, P~ {
            -NodoPriority~T, P~ front
            -NodoPriority~T, P~ rear
            -int size
            -Comparator~P~ COMPARADOR
            +QueuePriority(comparator: Comparator~P~)
            +QueuePriority()
            +isEmpty() boolean
            +size() int
            +enqueue(valor: T, priority: P) void
            +dequeue() T
            +peekPriority() P
            +peek() T
            +toString() String
        }
    }

    namespace stack {
        class Stack~T~ {
            -Nodo~T~ top
            -int size
            +size() int
            +isEmpty() boolean
            +peek() T
            +push(dato: T) void
            +pop() T
            +toString() String
        }
    }

    namespace tree {
        class BinarySearchTree~T~ {
            -NodoBinary~T~ raiz
            -int size
            +isEmpty() boolean
            +size() int
            +raiz() T
            +add(dato: T) void
            +existe(dato: T) boolean
            +buscar(dato: T) T
            +remove(dato: T) void
            +min() T
            +max() T
            +altura() int
            +inOrder() String
            +preOrder() String
            +postOrder() String
            +toString() String
        }
    }

    namespace sorts {
        class InsertionSort {
            +ordenar(array: T[], comparador: Comparator~T~)$ T[]
        }

        class SelectionSort {
            +ordenar(array: T[], comparador: Comparator~T~)$ T[]
        }
    }

    namespace nodos {
        class Nodo~T~ {
            -T dato
            -Nodo~T~ enlace
        }
        class DobleNodo~T~ {
            -T dato
            -DobleNodo~T~ izquierda
            -DobleNodo~T~ derecha
        }
        class NodoPriority~T, P~ {
            -T dato
            -P priority
            -NodoPriority~T, P~ enlace
        }
        class NodoBinary~T~ {
            -T dato
            -NodoBinary~T~ enlaceIzquierda
            -NodoBinary~T~ enlaceDerecha
        }
    }

    namespace exceptions {
        class UdelpException {
            +UdelpException(mensaje: String)
        }
    }

    Main ..> Hospital : usa
    Main ..> Paciente : muestra
    Main ..> UdelpException : captura

    Hospital *-- DoubleLinkedList : registro maestro
    Hospital *-- Queue : consultas generales
    Hospital *-- QueuePriority : urgencias
    Hospital *-- Stack : historial
    Hospital *-- BinarySearchTree : expedientes
    Hospital o-- Paciente : administra
    Hospital ..> InsertionSort : ordena con
    Hospital ..> SelectionSort : ordena con
    Hospital ..> UdelpException : lanza

    DoubleLinkedList *-- DobleNodo
    Queue *-- Nodo
    Stack *-- Nodo
    QueuePriority *-- NodoPriority
    BinarySearchTree *-- NodoBinary
~~~

## • Documentación Técnica
El proyecto implementa programación orientada a objetos donde separa la interfaz de usuario, la lógica de negocio, el modelo de dominio, los algoritmos de ordenamiento y las estructuras de datos desarrolladas desde cero.

* **Main:** Capa de presentación en consola: despliega el menú (opciones 0 a 14), lee y valida tipos numéricos, captura excepciones y precarga los datos iniciales de prueba.
* **Hospital, Paciente:** Capa de lógica de negocio y entidad de dominio. `Hospital` coordina y sincroniza las cinco estructuras de datos y las reglas del hospital; `Paciente` modela el expediente e implementa `Comparable<Paciente>`.
* **DoubleLinkedList<T>:** Estructura lineal doblemente enlazada para almacenar el registro maestro de pacientes.
* **Queue<T>, QueuePriority<T, P>:** Colas genéricas para consultas generales (FIFO) y atención de urgencias ordenada por prioridad con desempate por llegada.
* **Stack<T>:** Pila genérica (LIFO) para registrar el historial de atenciones y consultar la última atención realizada.
* **BinarySearchTree<T>:** Árbol binario de búsqueda genérico para indexar, buscar por ID y recorrer expedientes en preorden, inorden y postorden.
* **InsertionSort, SelectionSort:** Algoritmos de ordenamiento genéricos parametrizados mediante `Comparator<T>`.
* **Nodo, DobleNodo, NodoPriority, NodoBinary:** Nodos genéricos encapsulados que soportan los enlaces internos de cada estructura.
* **UdelpException:** Excepción personalizada para el manejo controlado de errores de estructuras y reglas de negocio.

## • Manual de Usuario
### 1. Requisitos
* **Requisitos:** JDK instalado (Java 25 para soporte de void main() e IO.println) y entorno de desarrollo (VS Code) o terminal.
* **Inicio del sistema:** Al ejecutar com.hospital.Main, el sistema precarga automáticamente 20 pacientes ficticios distribuidos en 3 especialidades (MEDICINA GENERAL, CARDIOLOGÍA y PEDIATRÍA), con 10 consultas generales y 10 urgencias listas para operar.



### 2. Compilación y Ejecución
#### Clonar repositorio
~~~bash
git clone https://github.com/hglxs/Sistema_de_Gestion_Hospitalaria.git
cd Sistema_de_Gestion_Hospitalaria/sistema-gestion-hospitalaria
~~~

#### Compilar proyecto
Para macOS / Linux / Git Bash
~~~bash
mkdir -p target/classes
javac -encoding UTF-8 -d target/classes -sourcepath src/main/java src/main/java/com/hospital/Main.java
~~~

Para Windows (PowerShell / CMD)
~~~bash
mkdir target\classes
javac -encoding UTF-8 -d target/classes -sourcepath src/main/java src/main/java/com/hospital/Main.java
~~~

#### Ejecutar proyecto
~~~bash
java -cp target/classes com.hospital.Main
~~~
