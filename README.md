<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Aparcamiento%20inteligente&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>aparcamiento inteligente</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de aparcamientos desde la consola. El programa cuenta con un menú principal de seis opciones que permite <b>registrar, editar, listar, buscar y eliminar</b> los aparcamientos registrados. Cada registro almacena información como el número o código del espacio, la placa del vehículo, el tipo de vehículo, el nombre del propietario, la fecha y hora de ingreso y el estado del espacio, utilizando arreglos con una capacidad máxima de <b>10 registros durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y organizar registros. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando otros lenguajes y tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar aparcamiento

<p align="justify">La opción <b>1) registrar aparcamiento</b> permite almacenar un nuevo registro en el sistema. Para comenzar, el programa genera un identificador mediante la operación <b>total + 1</b>, que representa el número del aparcamiento que se va a registrar. Después, solicita el <b>número o código del espacio, placa del vehículo, tipo de vehículo, nombre del propietario, fecha de ingreso, hora de ingreso y estado del espacio</b>. Los datos se almacenan en sus respectivos arreglos utilizando la posición indicada por la variable <b>total</b>. Finalmente, muestra el mensaje <b>"Aparcamiento registrado correctamente."</b> y aumenta la variable <b>total</b> en uno para contabilizar el nuevo registro. Los arreglos cuentan con una capacidad de 10 posiciones, aunque el código actual no incorpora una comprobación para impedir registros que superen ese límite.</p>

### ✏️ Editar aparcamiento

<p align="justify">La opción <b>2) editar aparcamiento</b> permite modificar la información de un aparcamiento registrado. Primero, el programa comprueba si existen registros almacenados mediante la condición <b>total == 0</b>. Si no existen aparcamientos, muestra el mensaje <b>"No existen aparcamientos registrados."</b>. En caso contrario, presenta una lista con el ID, espacio, placa, vehículo, propietario, fecha, hora y estado de cada registro. Después, solicita el ID del aparcamiento que se desea editar y comprueba que se encuentre dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 && idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición mediante <b>posicion = idBuscar - 1</b> y solicita nuevamente los siete datos del aparcamiento, actualizando directamente los valores de los arreglos correspondientes. Finalmente, muestra el mensaje <b>"Aparcamiento actualizado correctamente."</b>. Si el ID introducido no corresponde a un registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar aparcamientos

<p align="justify">La opción <b>3) listar aparcamientos</b> permite visualizar todos los registros almacenados en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen aparcamientos registrados, presenta el mensaje <b>"No existen aparcamientos registrados."</b>. Si hay registros disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de aparcamientos registrados. Durante el recorrido, muestra el ID, número o código del espacio, placa del vehículo, tipo de vehículo, nombre del propietario, fecha de ingreso, hora de ingreso y estado del espacio. Esta función facilita consultar todos los aparcamientos registrados sin necesidad de buscarlos individualmente.</p>

### 🔎 Buscar aparcamiento

<p align="justify">La opción <b>4) buscar aparcamiento</b> permite localizar un registro específico utilizando su ID. Primero, el programa comprueba si existen aparcamientos registrados mediante la condición <b>total == 0</b>. Si no existen registros, muestra el mensaje <b>"No existen aparcamientos registrados."</b>. En caso contrario, solicita el ID del aparcamiento que se desea buscar y comprueba que esté dentro del rango permitido mediante la condición <b>idBusqueda &gt;= 1 && idBusqueda &lt;= total</b>. Si el ID es válido, calcula la posición correspondiente mediante <b>posicion = idBusqueda - 1</b> y muestra los datos completos del aparcamiento encontrado: espacio, placa, vehículo, propietario, fecha, hora y estado. Si el ID introducido no corresponde a ningún registro existente, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda se realiza directamente mediante el identificador del registro.</p>

### 🗑️ Eliminar aparcamiento

<p align="justify">La opción <b>5) eliminar aparcamiento</b> permite eliminar un registro mediante su ID. Antes de comenzar, el programa comprueba si existen aparcamientos registrados. Si no hay registros, muestra el mensaje <b>"No existen aparcamientos registrados."</b>. Si existen aparcamientos disponibles, presenta una lista con sus respectivos datos para facilitar la selección. Después, solicita el ID del aparcamiento que se desea eliminar y comprueba que esté dentro del rango válido. Si el ID existe, calcula su posición mediante <b>posicion = idEliminar - 1</b> y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> controlado por la variable <b>i</b>, que desplaza una posición hacia la izquierda los datos posteriores en los siete arreglos: <b>espacios, placas, vehiculos, propietarios, fechas, horas y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Aparcamiento eliminado correctamente."</b>. Si el ID seleccionado no corresponde a un registro existente, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>6) salir</b> permite finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Aparcamiento Inteligente."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras se realizan las operaciones disponibles. La condición <b>opcion != 6</b> permite repetir el menú hasta que el usuario seleccione la opción 6. Una vez finalizado el ciclo, se utiliza <b>entrada.close()</b> para cerrar el objeto Scanner y terminar la ejecución del programa.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de aparcamientos registrados, recorrer los arreglos, identificar los registros que se desean editar, buscar o eliminar y determinar la posición correspondiente de cada aparcamiento. Cada variable cumple una función específica dentro de las operaciones de gestión de los registros.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Almacena la cantidad actual de aparcamientos registrados.

🔄 **I:** Funciona como contador en los ciclos <b>for</b> y permite recorrer los arreglos y reorganizar los registros durante la eliminación.

🆔 **Id:** Almacena el identificador generado para el nuevo aparcamiento.

🔎 **IdBuscar:** Almacena el ID introducido para seleccionar el aparcamiento que se desea editar.

🔍 **IdBusqueda:** Almacena el ID utilizado para buscar un aparcamiento.

🗑️ **IdEliminar:** Almacena el ID del aparcamiento que se desea eliminar.

📍 **Posicion:** Almacena la posición del arreglo correspondiente al ID seleccionado.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan siete arreglos relacionados con la información de cada aparcamiento. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a un mismo registro. Por ejemplo, la información de un aparcamiento almacenado en la posición <b>0</b> se encuentra distribuida entre <b>espacios[0], placas[0], vehiculos[0], propietarios[0], fechas[0], horas[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los registros mediante sus posiciones correspondientes.</p>

🅿️ **Espacios[10]:** Almacena los números o códigos de los espacios de aparcamiento.

🚘 **Placas[10]:** Almacena las placas de los vehículos registrados.

🚗 **Vehiculos[10]:** Almacena los tipos de vehículos.

👤 **Propietarios[10]:** Almacena los nombres de los propietarios.

📅 **Fechas[10]:** Almacena las fechas de ingreso de los vehículos.

🕒 **Horas[10]:** Almacena las horas de ingreso de los vehículos.

📌 **Estados[10]:** Almacena los estados de los espacios de aparcamiento.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if-else</b> para comprobar si existen aparcamientos registrados antes de realizar determinadas operaciones y verificar que el ID introducido por el usuario se encuentre dentro del rango permitido. Estas condiciones permiten determinar si se puede continuar con una operación o si es necesario mostrar un mensaje indicando que no existen registros o que el ID seleccionado no corresponde a un aparcamiento existente.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los aparcamientos registrados y reorganizar los datos cuando se elimina un registro. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal para que el usuario pueda ejecutar las diferentes operaciones disponibles hasta seleccionar la opción de salida.</p>

### 🎯 Estructura switch

<p align="justify">El programa evalúa el valor almacenado en la variable <b>opcion</b> mediante la estructura <b>switch</b> y ejecuta el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la declaración de arreglos para establecer la capacidad de almacenamiento de la información de los aparcamientos. Se definieron <b>siete arreglos de tipo String con 10 posiciones cada uno</b>, lo que permite almacenar hasta 10 registros durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y el total actual de aparcamientos. Sin embargo, el código no incluye una validación que impida superar la capacidad establecida.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un aparcamiento para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los siete arreglos: <b>espacios, placas, vehiculos, propietarios, fechas, horas y estados</b>. Después, la variable <b>total</b> disminuye en uno. De esta manera, los aparcamientos posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los aparcamientos registrados. La operación <b>crear</b> corresponde a <b>registrar aparcamiento</b>, donde se introducen los datos de un nuevo registro; <b>leer</b> se realiza mediante las opciones <b>buscar aparcamiento y listar aparcamientos</b>; <b>actualizar</b> corresponde a <b>editar aparcamiento</b>, donde se modifican los datos de un registro existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar aparcamiento</b>. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./aparcamiento_inteligente.png" alt="diagrama de flujo de aparcamiento inteligente" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen aparcamientos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar y eliminar aparcamientos</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen registros almacenados, muestra el mensaje <b>"No existen aparcamientos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando no hay aparcamientos registrados.</p>

### ❌ ID no encontrada

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar aparcamientos</b>. El programa comprueba que el ID introducido por el usuario sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si el identificador no se encuentra dentro del rango permitido, muestra el mensaje <b>"ID no encontrada."</b>. Esta comprobación evita acceder a posiciones que no corresponden a los aparcamientos registrados.</p>

### 🔢 Selección de aparcamientos

<p align="justify">El programa utiliza las variables <b>idBuscar, idBusqueda e idEliminar</b> para identificar el aparcamiento que se desea editar, buscar o eliminar. Después de recibir el identificador, comprueba que se encuentre dentro del rango comprendido entre <b>1 y total</b>. Si la selección es válida, calcula la posición correspondiente restando uno al ID mediante la operación <b>posicion = ID - 1</b>. De esta manera, el programa relaciona el identificador mostrado al usuario con la posición utilizada internamente en los arreglos.</p>

### ⚠️ Capacidad de almacenamiento

<p align="justify">Los siete arreglos del programa tienen una capacidad máxima de <b>10 posiciones</b>. La variable <b>total</b> controla la cantidad de aparcamientos registrados y permite identificar la siguiente posición disponible durante el registro. Sin embargo, el código actual no incorpora una condición para comprobar si se ha alcanzado la capacidad máxima antes de almacenar un nuevo aparcamiento. Por esta razón, intentar registrar más de 10 aparcamientos puede provocar un error al acceder a una posición fuera de los límites de los arreglos.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú principal. Esta condición permite informar al usuario cuando selecciona una opción que no se encuentra disponible.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de aparcamientos en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20Java%20%7C%20aparcamiento%20inteligente&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>