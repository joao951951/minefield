package model;

import exception.ExplosionException;

import java.util.ArrayList;
import java.util.List;

public class Field {

    private final int row;
    private final int column;

    private boolean mine = false;
    private boolean open = false;
    private boolean marked = false;

    private List<Field> neighbors = new ArrayList<>();

    public Field(int row, int column) {
        this.row = row;
        this.column = column;

    }

    public void alterState() {
        if(!open) {
            marked = !marked;
        }
    }

    protected boolean openField(){
        if(!open && !marked) {
            this.open = true;
            if(this.mine) {
                throw new ExplosionException("Boom!");
            }
            if(isNeighborSafe()) {
                neighbors.forEach(n -> n.openField());
            }
            return true;
        }
        return false;
    }

    public boolean addNeighbor(Field neighbor) {
        if (isNeighbor(neighbor)) {
            this.neighbors.add(neighbor);
            return true;
        } else {
            return false;
        }
    }

    public boolean isNeighbor(Field neighbor) {
        boolean differentRow = this.row != neighbor.row;
        boolean differentColumn = this.column != neighbor.column;
        boolean diagonal = differentRow && differentColumn;

        int deltaRow = Math.abs(this.row - neighbor.row);
        int deltaColumn = Math.abs(this.column - neighbor.column);
        int deltaFinal = deltaRow + deltaColumn;

        if (!diagonal && deltaFinal == 1) {
            return true;
        } else if (diagonal && deltaFinal == 2) {
            return true;
        } else {
            return false;
        }
    }

    boolean isNeighborSafe(){
        return neighbors.stream().noneMatch(n -> n.mine);
    }
}
