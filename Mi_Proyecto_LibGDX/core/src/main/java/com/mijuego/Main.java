package com.mijuego;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
//estas importaciones son como el Scanner, en este caso son las funciones de LibGDX, NO le muevan


/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter{
    private SpriteBatch batch;
    private Texture image;
    private BitmapFont fuente;
    private BitmapFont fuenteTitulo;
    private String jugar = "JUGAR";
    private String opns = "OPCIONES";
    private String salir = "SALIR";
    private int selecion = 1;
    //Aqui se declaran nuestras variables, usen "private" para que no se modifique el valor de las variables en otra clase
    //Las variables jugar, opns y salir, aun no se han usado, pensaba usarlas para que al momento de seleccionarlas cambie...
    //la pantalla a esa opcion, paro aun no estoy seguro, si les encuentran un mejor uso, adelante

    @Override
    public void create(){
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
        fuente = new BitmapFont();
        fuente.getData().setScale(1f);
        fuenteTitulo = new BitmapFont();
        fuenteTitulo.getData().setScale(2f);
        fuenteTitulo.setColor(0.74f, 0.63f, 0.85f, 1f);
        
        informacion();
        //Aqui en create preparamos los objetos y las funciones que el juego... 
        //necesita para iniciar, en este caso la fuente del texto en los menus y la fuente del titulo
        //Ademas desde aqui podemos insetar imagenes como en la linea 27, esa imagen es el logo de LibGDX...
        //viene por defecto pero lo podemos cambiar a una de nuestro gusto y dibujarla en "render"
    }
    public void informacion(){
        System.out.println("Bienvenido al Solitario");
        System.out.println("Preparando el juego, espere porfavor...");
        //aqui puse este metodo para mostrar informacion en la consola cuando arranque el programa
    }
    
    @Override
    public void render(){
        ScreenUtils.clear(0.09f, 0.047f, 0.122f, 1f);
        batch.begin();
        fuenteTitulo.draw(batch, "SOLITARIO", 100, 300);
        dibujarOpn(jugar, 1, 250);
        dibujarOpn(opns, 2, 200);
        dibujarOpn(salir, 3, 150);
        batch.end();
        
        if(Gdx.input.isKeyJustPressed(Input.Keys.DOWN)){
            selecion++;
            
            if(selecion > 3){
                selecion = 1;}
        }
        if(Gdx.input.isKeyJustPressed(Input.Keys.UP)){
            selecion--;

            if(selecion < 1){
                selecion = 3;}
        }
        //aqui en render se ejecutan las variables y procesos que declaramos en create y en el Main
        //en la seccion donde inicia Batch (Linea 50 a la 55) pueden agregar "batch.draw(image, X, Y);"... 
        //para dibujar una imagen que debe estar en la carpeta Assets, siempre y cuando este dentro de Begin y End
    
    }
    public void dibujarOpn(String texto, int numOpn, int Y){
        if(selecion == numOpn){
            fuente.setColor(1f, 1f, 1f, 1f);
        }else{
        fuente.setColor(0.74f, 0.63f, 0.85f, 1f);
        }

    fuente.draw(batch, texto, 100, Y);
    //Cree este metodo para cuando se seleccione una opcion en el menu se coloree de otra tonalidad, es ajustable
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
        //Aqui es solo para liberar espacio de las funciones que no se estan usando en el momento...
        //conforme agreguemos mas funciones, habra que poneras aqui para que el programa no consuma...
        //recursos renderizando funciones y objetos cuando no estan en uso o en segundo plano
    }
    
//OJO, avisen para cualquier cambio en el codigo, en caso de errore o fallos saber si...
//alguna de las modificaciones es la causante o si interfiere con algo, iwal tengan cuidado al escribir

//Ahh otra cosa, para correr el programa, haganlo desde la ubicacion del proyecto principal, en la carpeta...
//"Sub Projects" ahi hay un archivo llamado "lwjgl3", corran ese para ver los cambios en el codigo
//Solo piquenlo y le dan al f6 o a Run y ya    
}
