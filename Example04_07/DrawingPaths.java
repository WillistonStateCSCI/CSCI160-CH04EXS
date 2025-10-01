/* Drawing Shapes Using Paths
   Anderson, Franceschi
*/

import javafx.application.Application;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
 
public class DrawingPaths extends Application 
{
    @Override
    public void start( Stage stage ) 
    {
        // set up window title and size
        GraphicsContext gc = JIGraphicsUtility.setUpGraphics( 
                  stage, "Using Paths", 700, 400 );
                  
        // drawing a triangle
        // 1. create the path
        int startX = 175;
        int startY = 120;
        gc.beginPath( );
        gc.moveTo( startX, startY );
        gc.lineTo( startX - 50, startY + 175 );
        gc.lineTo( startX + 50, startY + 175 );
        gc.closePath( );
        
        // 2 draw the path
        gc.setStroke( Color.CRIMSON );
        gc.stroke( );
        
        // draw a hexagon 
        // 1. create the path
        startX = 350;
        startY = 200;
        gc.beginPath( );
        gc.moveTo( startX, startY );
        gc.lineTo( startX + 50, startY - 100 );
        gc.lineTo( startX + 175, startY - 100 );
        gc.lineTo( startX + 225, startY );
        gc.lineTo( startX + 175, startY + 100 );
        gc.lineTo( startX + 50, startY + 100 );
        gc.closePath( );
        
        // 2. draw the path
        gc.setFill( Color.CORNFLOWERBLUE );
        gc.fill( );
    }    
    
    public static void main( String [] args ) 
    {
        launch( args );
    }    
}