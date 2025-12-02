# Patrón Builder – Ejemplo en Java (Ladrillos)

Este proyecto demuestra el **Patrón de Diseño Builder** utilizando un ejemplo de construcción de ladrillos con diferentes características.

## Objetivo

El patrón **Builder** permite construir objetos complejos paso a paso, separando la construcción de la representación final. Es ideal cuando un objeto tiene muchas variaciones o combinaciones posibles.

En este ejemplo, construiremos distintos tipos de **Ladrillos** variando:

* Material (arcilla, cemento)
* Tamaño (pequeño, mediano, grande)
* Color
* Resistencia

## Estructura del Proyecto

```
builder-ladrillos/
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── example
                    ├── Main.java
                    ├── builder
                    │   ├── Ladrillo.java
                    │   ├── LadrilloBuilder.java
                    │   ├── LadrilloDirector.java
                    │   ├── LadrilloDeArcillaBuilder.java
                    │   └── LadrilloDeCementoBuilder.java
                    └── util
                        └── Color.java
```

## Descripción de Componentes

### Ladrillo

Objeto final que se construye mediante el builder.

### LadrilloBuilder (abstracto)

Define los métodos para construir cada parte del ladrillo.

### LadrilloDeArcillaBuilder / LadrilloDeCementoBuilder

Implementaciones concretas que definen cómo se construyen los ladrillos según su tipo.

### LadrilloDirector

Orquesta el proceso de construcción paso a paso.

### Main

Punto de entrada del proyecto. Crea ladrillos usando el director y los builders concretos.

## Ejemplo de Uso

```java
LadrilloDirector director = new LadrilloDirector();

LadrilloBuilder builderArcilla = new LadrilloDeArcillaBuilder();
Ladrillo ladrilloArcilla = director.construirLadrilloFuerte(builderArcilla);
System.out.println(ladrilloArcilla);

LadrilloBuilder builderCemento = new LadrilloDeCementoBuilder();
Ladrillo ladrilloCemento = director.construirLadrilloLigero(builderCemento);
System.out.println(ladrilloCemento);
```

## Cómo compilar y ejecutar

### Compilar

```
mvn clean install
```

### Ejecutar

```
mvn exec:java -Dexec.mainClass="com.example.Main"
```

## Beneficios del Patrón Builder

* Separa la lógica de construcción del objeto final.
* Permite reusar pasos de construcción con diferentes representaciones.
* Facilita la creación de objetos inmutables o con múltiples configuraciones.

## Mejoras posibles

* Agregar más tipos de ladrillos (yeso, ecológico).
* Extender características.
* Leer configuraciones desde archivo JSON o YAML.
