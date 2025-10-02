package com.java.practice.zoho.advance.round3.coding;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
class Node{
    private int row=0;
    private int col=0;

    Node(int row,int col){
        this.row=row;
        this.col=col;
    }

    public int getColumn(){
        return col;
    }
    public int getRow(){
        return row;
    }
}
class SnakeIterative{
    private char[][] snakeBoard=null;
    private Queue<Node> queue=new LinkedList<>();
    private  Queue<Node> food=new LinkedList<>();
    public SnakeIterative(int row,int col){
        snakeBoard=new char[row][col];

        food.add(new Node(1,0));
        food.add(new Node(2,2));
        food.add(new Node(3,4));
        food.add(new Node(5,2));
        food.add(new Node(4,5));

        displayFood(food.poll());
    }

   public void initiateSnake(){
        int row=0;
        int col=0;
        snakeBoard[row][col]='.';
        while(true){
            printSnake();
            System.out.print("Enter a position:");
            Scanner scan=new Scanner(System.in);
            char direction=scan.next().charAt(0);

            if(direction=='U') snakeMove(--row,col);
            if(direction=='D') snakeMove(++row,col);
            if(direction=='R') snakeMove(row,++col);
            if(direction=='L') snakeMove(row,--col);
        }
   }
   public void snakeMove(int row,int col){
        if(row>=0 && row<snakeBoard.length && col>=0 && col< snakeBoard.length){
            queue.add(new Node(row,col));
            if(snakeBoard[row][col]!='X'){
                Node node=queue.poll();
                int r=node.getRow();
                int c=node.getColumn();
                snakeBoard[r][c]='\0';
            }
            if(snakeBoard[row][col]=='X'){
                if(food.isEmpty()){
                    moveForwardAndPrint(row,col);
                    System.out.println("Game Over!!!!");
                    System.exit(0);
                }
                displayFood(food.poll());
            }
            if(snakeBoard[row][col]=='.'){
                System.out.println("Game Over!!!");
                System.exit(0);
            }
            moveForwardAndPrint(row,col);
        }else{
            System.out.println("!Invalid move");
            System.exit(0);
        }
   }
   public void displayFood(Node node){
        int r=node.getRow();
        int c=node.getColumn();
        snakeBoard[r][c]='X';
   }
   public void moveForwardAndPrint(int row,int col){
        snakeBoard[row][col]='.';
        printSnake();
   }
   public void printSnake(){
        for(char[] chars:snakeBoard){
            for(int j=0;j<snakeBoard[0].length;++j){
                System.out.print(chars[j]+" ");
            }
            System.out.println();
        }
   }
}
public class SnakeGame {
    public static void main(String[] args) {
        SnakeIterative snakeIterative=new SnakeIterative(6,6);
        snakeIterative.initiateSnake();
    }
}
