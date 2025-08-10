import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import java.util.Random;
import javax.swing.*;

public class pacman extends JPanel implements ActionListener, KeyListener {

    // class for the blocks position
    class Block{
        int x;
        int y;
        int width;
        int height;
        Image image;

    // to Restart the game the xy starting positions
        int startX;
        int startY;
        char direction = 'U';    //U D L R
        int velocityX = 0;
        int velocityY = 0;

        // constructor
        Block(Image image, int x, int y, int width, int height ){
            this.image = image;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.startX = x;
            this.startY = y;
        }


        void updateDirection(char direction){
            char prevDirection = this.direction;
            this.direction = direction;
            updateVelocity();
            this.x += this.velocityX;
            this.y += this.velocityY;
             

        //    for ghost or pacman to stop, when wall is there
            for(Block wall : walls) {
                if(collision (this, wall)) {
                    this.x -= this.velocityX;
                    this.y -= this.velocityY;
                    this.direction = prevDirection;
                    updateVelocity();
                }
            }
        }

        void updateVelocity(){
            if(this.direction == 'U') {
                this.velocityX = 0;
                this.velocityY = -tileSize/4;
            }
            else if(this.direction == 'D') {
                this.velocityX = 0;
                this.velocityY = tileSize/4;
            }
            else if(this.direction == 'L') {
                this.velocityX = -tileSize/4;
                this.velocityY = 0;
            }
            else if(this.direction == 'R') {
                this.velocityX = tileSize/4;
                this.velocityY = 0;
            }
        }

        // collision of pacman with ghosts 
        void reset() {
            this.x = this.startX;
            this.y = this.startY;
        }
    }


        private int rowCount = 21;
        private int columnCount = 19;
        private int tileSize = 32;
        private int boardWidth = columnCount * tileSize;
        private int boardHeight = rowCount * tileSize;

        // member variable to store the images
        private Image wallImage;
        private Image blueGhostImage;
        private Image orangeGhostImage;
        private Image pinkGhostImage;
        private Image redGhostImage;

        private Image pacmanUpImage;
        private Image pacmanDownImage;
        private Image pacmanLeftImage;
        private Image pacmanRightImage;

    //X = wall, O = skip, P = pac man, ' ' = food
    //Ghosts: b = blue, o = orange, p = pink, r = red
    private String[] tileMap = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "O       bpo       O",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX" 
    };

        // create hashsets[these are the representation of the objects in our game]
        HashSet<Block> walls;
        HashSet<Block> foods;
        HashSet<Block> ghosts;
        Block pacman; 

        Timer gameLoop;

        // for ghost movement and directions
        char[] directions = {'U', 'D', 'L', 'R' };   //up down left right directions
        Random random = new Random();

        // now the logic of the game..
        int score = 0;
        int lives = 3;
        boolean gameOver = false;

        // constructor code
        pacman(){
            setPreferredSize(new Dimension(boardWidth, boardHeight));
            setBackground(Color.BLACK);
            addKeyListener(this);
            setFocusable(true);

            // load the images in constructor
            wallImage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
            blueGhostImage = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
            orangeGhostImage = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();
            pinkGhostImage = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
            redGhostImage = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();

            pacmanUpImage = new ImageIcon(getClass().getResource("./pacmanUp.png")).getImage();
              pacmanDownImage = new ImageIcon(getClass().getResource("./pacmanDown.png")).getImage();
                pacmanLeftImage = new ImageIcon(getClass().getResource("./pacmanLeft.png")).getImage();
                  pacmanRightImage = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();

            loadMap();

            // now itiration of ghost begins
            for (Block ghost : ghosts) {
                char newDirection = directions[random.nextInt(4)];
                ghost.updateDirection(newDirection);
            }



            // how long it takes to start thr timer 
            gameLoop = new Timer(50, this);
            gameLoop.start();
            // System.out.println(walls.size());
            //  System.out.println(foods.size());
            //   System.out.println(ghosts.size());
        } 

//   creating the objects for wallfoodghost
 public void loadMap(){

    // initializing the hash sets
    walls = new HashSet<Block>();
    foods = new HashSet<Block>();
    ghosts = new HashSet<Block>();

    // for the map
    for (int r = 0; r < rowCount; r++){
        for (int c = 0; c < columnCount; c++){
            String row = tileMap[r];
            char tileMapChar = row.charAt(c);

            // for width and height
            int x = c*tileSize; //column*tsize
            int y = r*tileSize; //row*tsize

            if(tileMapChar == 'X'){
                // block wall
                Block wall = new Block(wallImage, x, y, tileSize, tileSize );
                walls.add(wall);
            }
            
            else if(tileMapChar =='b'){
                // blue ghost 
                Block ghost = new Block(blueGhostImage, x, y, tileSize, tileSize);
                ghosts.add(ghost);
            }
            else if(tileMapChar =='o'){
                // orange ghost 
                Block ghost = new Block(orangeGhostImage, x, y, tileSize, tileSize);
                ghosts.add(ghost);
            }
            else if(tileMapChar =='p'){
                // Pink ghost 
                Block ghost = new Block(pinkGhostImage, x, y, tileSize, tileSize);
                ghosts.add(ghost);
            }
            else if(tileMapChar =='r'){
                //red ghost 
                Block ghost = new Block(redGhostImage, x, y, tileSize, tileSize);
                ghosts.add(ghost);
            }

            else if(tileMapChar =='P'){
                // PACMAN 
                pacman = new Block(pacmanRightImage, x, y, tileSize, tileSize);
            }
            else if(tileMapChar == ' '){
                // food 
                Block food = new Block(null, x + 14, y + 14, 4, 4);
                foods.add(food);
            } 
    
        }
    }
 }


//  for invoke the function from JPanel 
  public void paintComponent(Graphics g){
    super.paintComponent(g);
    draw(g);
  }

  public void draw(Graphics g){
    g.drawImage(pacman.image, pacman.x, pacman.y, pacman.width, pacman.height, null);

    for (Block ghost : ghosts){
        g.drawImage(ghost.image, ghost.x, ghost.y, ghost.width, ghost.height, null);
    }
    for (Block wall : walls){
        g.drawImage(wall.image, wall.x, wall.y, wall.width, wall.height, null);
    }
    g.setColor(Color.WHITE);
    for (Block food : foods){
        g.fillRect(food.x, food.y, food.width, food.height);
    }

    // scores
    g.setFont(new Font("Arial", Font.PLAIN, 18));
     if (gameOver){
    g.drawString("Game Over: " + String.valueOf(score), tileSize/2, tileSize/2);
}
    else {
        g.drawString("x" + String.valueOf(lives) + "Score:" + String.valueOf(score), tileSize/2, tileSize/2);
    }
  }


//  to move pacman in actual state
  public void move() {
    pacman.x += pacman.velocityX;
    pacman.y += pacman.velocityY;

    // check wall collision
    for(Block wall : walls) {
        if(collision(pacman, wall)) {
            pacman.x -= pacman.velocityX;
            pacman.y -= pacman.velocityY;
            break;
        }
    }

    // check ghost collision 
    for (Block ghost : ghosts) {
        if (collision(ghost, pacman)) {
            lives -= 1;
            if (lives == 0) {
                gameOver = true;
                return;
            }
            resetPositions();
        }

        if (ghost.y == tileSize*9 && ghost.direction != 'U' && ghost.direction != 'D') {
            ghost.updateDirection('U');
        }
        ghost.x += ghost.velocityX; //move step forward
        ghost.y += ghost.velocityY;


        // for the direction of ghosts according to wall 
        for (Block wall : walls)
        //if ghost collide with wall
        {
            if (collision(ghost, wall) || ghost.x <= 0 || ghost.x + ghost.width >= boardWidth)  
             { 

                ghost.x -= ghost.velocityX; //stop the ghosts [-=]
                ghost.y -= ghost.velocityY; 
                
                // if ghost collide then immediately change the directions   
                char newDirection = directions[random.nextInt(4)];
                ghost.updateDirection(newDirection);         
            }

            

        }
    }

    // check food collision 
    Block foodEaten = null; //pacman haven't eat the food yet

    // now the food process 
    for (Block food : foods) {
        if (collision(pacman, food)) {
            foodEaten = food;
            score += 10;
        }
    }
    foods.remove(foodEaten);

    if (foods.isEmpty()) {
        loadMap();
        resetPositions();
    }
  }

  public boolean collision(Block a, Block b) {
    return a.x < b.x + b.width &&
           a.x + a.width > b.x &&
           a.y < b.y + b.height &&
           a.y + a.height > b.y;

  }

  public void resetPositions() {
    pacman.reset();

    // pacman movement [0] untill the player starts the game 
    pacman.velocityX = 0;
    pacman.velocityY = 0;

    // same for the each ghost 
    for (Block ghost : ghosts) {
        ghost.reset();
        char newDirection = directions[random.nextInt(4)];
        ghost.updateDirection(newDirection);
    }
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    move();
    repaint();
    if (gameOver) {
        gameLoop.stop();
    }
}


//  for keys methods 
  @Override
  public void keyTyped(KeyEvent e) {}  

  @Override
  public void keyPressed(KeyEvent e) {}

  @Override
  public void keyReleased(KeyEvent e) {
    if (gameOver) {
        loadMap();
        resetPositions();
        lives =  3;
        score = 0;
        gameOver = false;
        gameLoop.start();
    }
//    System.out.println("KeyEvent: " + e.getKeyCode());
      if (e.getKeyCode() == KeyEvent.VK_UP) {
        pacman.updateDirection('U');
      }

      else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
        pacman.updateDirection('D');
      }

      else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
        pacman.updateDirection('L');
      }

      else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
        pacman.updateDirection('R');
      }


    //    for the images of pacman facing different directions
    if (pacman.direction == 'U') {
        pacman.image = pacmanUpImage;
    }

    else if (pacman.direction == 'D') {
        pacman.image = pacmanDownImage;
    }

    else if (pacman.direction == 'L') {
        pacman.image = pacmanLeftImage;
    }

    else if (pacman.direction == 'R') {
        pacman.image = pacmanRightImage;
    }
   
  }
}
