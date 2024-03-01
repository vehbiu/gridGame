package me.vehbi.gridgame.game;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Button;
import me.vehbi.gridgame.GameController;


public class BoardItem {
    private int x;
    private int y;
    private boolean isBuilding;
    private boolean isPerson;
    private Button button;
    private final AnimationTimer personTimer = new AnimationTimer() {
        private long goAt = 0;

        @Override
        public void handle(long l) {
            if (goAt == 0) {
                goAt = System.currentTimeMillis() + 500;
            };
            if (System.currentTimeMillis() < goAt) {
                return;
            }

            goAt = System.currentTimeMillis() + 500;
            for (int i = 0; i < GameController.SIZE; i++) {
                for (int j = 0; j < GameController.SIZE; j++) {
                    if (!GameController.board[i][j].isPerson()) continue;
                    if (distanceTo(GameController.board[i][j]) > 3) continue; // Max 3 block to detect them
                    if (distanceTo(GameController.board[i][j]) == 1) stop();
                    Direction dir = getWayTowards(GameController.board[i][j]);
                    if (dir == null) continue;
                    go(dir);
                    return;
                }
            }

            if (isLeftClear()) {
                setPerson(false);
                go(Direction.LEFT);
            } else if (isRightClear()) {
                setPerson(false);
                go(Direction.RIGHT);
            } else if (isTopClear()) {
                setPerson(false);
                go(Direction.UP);
            } else if (isBottomClear()) {
                setPerson(false);
                go(Direction.DOWN);
            }
        }
    };

    public BoardItem(Button button, int x, int y) {
        this.button = button;
        this.x = x;
        this.y = y;
    }

    public boolean isUnoccupied() {
        return !isBuilding && !isPerson;
    }
    public boolean isLeftClear() {
        return (x > 0) && GameController.board[x - 1][y].isUnoccupied();
    }
    public boolean isRightClear() {
        return (x < GameController.SIZE - 1) && GameController.board[x + 1][y].isUnoccupied();
    }
    public boolean isTopClear() {
        return (y > 0) && GameController.board[x][y - 1].isUnoccupied();
    }
    public boolean isBottomClear() {
        return (y < GameController.SIZE - 1) && GameController.board[x][y + 1].isUnoccupied();
    }


    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isPerson() {
        return isPerson;
    }

    public void setPerson(boolean person) {
        if (person) {
            personTimer.start();
        } else {
            personTimer.stop();
        }
        isPerson = person;
        button.setText(person ? "P" : "");
    }

    public boolean isBuilding() {
        return isBuilding;
    }

    public void setBuilding(boolean building) {
        isBuilding = building;
        button.setText("B");
    }

    public int distanceTo(BoardItem item) {
        return Math.abs(x - item.getX()) + Math.abs(y - item.getY());
    }
    public Direction getWayTowards(BoardItem item) {
        if (item.getX() > x) {
            return Direction.RIGHT;
        } else if (item.getX() < x) {
            return Direction.LEFT;
        } else if (item.getY() > y) {
            return Direction.DOWN;
        } else if (item.getY() < y) {
            return Direction.UP;
        }
        return null;
    }

    private void go(Direction dir) {
        switch (dir) {
            case LEFT -> {
                setPerson(false);
                GameController.board[x - 1][y].setPerson(true);
            }
            case RIGHT -> {
                setPerson(false);
                GameController.board[x + 1][y].setPerson(true);
            }
            case UP -> {
                setPerson(false);
                GameController.board[x][y - 1].setPerson(true);
            }
            case DOWN -> {
                setPerson(false);
                GameController.board[x][y + 1].setPerson(true);
            }
        }
    }

    public void spawnPlayer() {
        if (isLeftClear()) {
            go(Direction.LEFT);
            System.out.println("spawning to left");
        } else if (isTopClear()) {
            go(Direction.UP);
            System.out.println("spawning to top");
        } else if (isRightClear()) {
            go(Direction.RIGHT);
            System.out.println("spawning to right");
        } else if (isBottomClear()) {
            go(Direction.DOWN);
            System.out.println("spawning to bottom");
        }
    }



//    public void moveWithTimer() {
//        final Position startedPos = getBorderPos();
//        final long[] lastWent = {System.currentTimeMillis() - 500};
//        AtomicInteger newX = new AtomicInteger(x);
//        AtomicInteger newY = new AtomicInteger(y);
//        for (int i = 0; i < GameController.SIZE; i++) {
//            for (int j = 0; j < GameController.SIZE; j++) {
//                GameController.board[i][j].getButton().setCursor(GameController.disabledCursor);
//                if (!GameController.board[i][j].isBorder()) {
//                    GameController.board[i][j].getButton().setDisable(true);
//                }
//            }
//        }
//
//        final OwnedItem oitem = PlayerPicker.getSelectedItem();
//        PlayerPicker.getSelected().removeItem(oitem.getItem());
//
//        final Item itm = oitem.getItem();
//        (new AnimationTimer() {
//            @FXML
//            private void _stop() {
//                GameController.IS_MOVING = false;
//                for (int i = 0; i < GameController.SIZE; i++) {
//                    for (int j = 0; j < GameController.SIZE; j++) {
//                        GameController.board[i][j].getButton().setCursor(null);
//                        GameController.board[i][j].getButton().setDisable(false);
//                    }
//                }
//                GameController.board[newX.get()][newY.get()].setOccupied(true);
//                stop();
//            }
//
////            @Override
////            public void handle(long l) {
////                if (System.currentTimeMillis() - lastWent[0] < 75) {
////                    return;
////                }
////                GameController.IS_MOVING = true;
////                lastWent[0] = System.currentTimeMillis();
////                switch (startedPos) {
////                    case BOTTOM -> {
////                        if (newY.get() <= 0 || GameController.board[x][newY.get() - 1].cantMove(itm)) {
////                            _stop();
////                            return;
////                        }
////                        GameController.board[x][newY.get()].setItem(null);
////                        GameController.board[x][newY.decrementAndGet()].setItem(itm);
////                    }
////                    case TOP -> {
////                        if (newY.get() >= (GameController.SIZE - 1) || GameController.board[x][newY.get() + 1].cantMove(itm)) {
////                            _stop();
////                            return;
////                        }
////                        GameController.board[x][newY.get()].setItem(null);
////                        GameController.board[x][newY.incrementAndGet()].setItem(itm);
////                    }
////
////                    case LEFT -> {
////                        if (newX.get() >= (GameController.SIZE - 1) || GameController.board[newX.get() + 1][y].cantMove(itm)) {
////                            _stop();
////                            return;
////                        }
////                        GameController.board[newX.get()][y].setItem(null);
////                        GameController.board[newX.incrementAndGet()][y].setItem(itm);
////                    }
////
////                    case RIGHT -> {
////                        if (newX.get() <= 0 || GameController.board[newX.get() - 1][y].cantMove(item)) {
////                            _stop();
////                            return;
////                        }
////                        GameController.board[newX.get()][y].setItem(null);
////                        GameController.board[newX.decrementAndGet()][y].setItem(itm);
////                    }
////
////                }
////
////            }
////        }).start();

//        PlayerPicker.reloadData();

//    }
}
