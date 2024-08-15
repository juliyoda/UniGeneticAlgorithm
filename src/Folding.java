import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static java.lang.Math.abs;

public class Folding implements Cloneable {
    private Direction[] directions;
    private Type[] types;
    private Position[] positions;

    private double fitness;
    private double overlappings;
    private double hydrophobicBonds;

    public Folding(String aminoAcidSequence, Direction[] randomDirections) {
        this.directions = new Direction[aminoAcidSequence.length()];
        this.types = new Type[aminoAcidSequence.length()];
        this.positions = new Position[aminoAcidSequence.length()];

        Position position = new Position(0, 0);

        for (int i = 0; i < aminoAcidSequence.length(); i++) {
            this.directions[i] = randomDirections[i];

            System.out.println("Directions: " + this.directions[i]);

            switch (aminoAcidSequence.charAt(i)) {
                case '0':
                    this.types[i] = Type.H;
                    break;
                case '1':
                    this.types[i] = Type.P;
                    break;
            }

            if (i == 0) {
                this.positions[i] = position;
            } else {
                position = switch (this.directions[i - 1]) {
                    case NORTH -> new Position(position.getX(), position.getY() + 1);
                    case EAST -> new Position(position.getX() + 1, position.getY());
                    case SOUTH -> new Position(position.getX(), position.getY() - 1);
                    case WEST -> new Position(position.getX() - 1, position.getY());
                    case NONE -> null;
                };
                positions[i] = position;
            }

            System.out.println("Positions: " + this.positions[i].getX() + " " + this.positions[i].getY());

        }

        this.fitness();
    }

    @Override
    public Folding clone() {
        try {
            Folding cloned = (Folding) super.clone();

            cloned.directions = directions.clone();
            cloned.types = types.clone();
            cloned.positions = new Position[positions.length];
            for (int i = 0; i < positions.length; i++) {
                cloned.positions[i] = new Position(positions[i].getX(), positions[i].getY());
            }

            return cloned;

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public double fitness() {
        double hydrophobicBonds = 0;
        double overlappings = 0;

        Position positionCurrent;
        Position positionNext;

        for (int i = 0; i < directions.length - 1; i++) {
            for (int j = i + 2; j < directions.length; j++) {
                positionCurrent = positions[i];
                positionNext = positions[j];

                if (positionCurrent.getX() == positionNext.getX() && positionCurrent.getY() == positionNext.getY()) {
                    overlappings++;
                } else if (positionCurrent.isAdjacent(positionNext)) {
                    if (types[i] == Type.H && types[j] == Type.H) {
                        hydrophobicBonds++;
                    }
                }
            }
        }

        this.overlappings = overlappings;
        this.hydrophobicBonds = hydrophobicBonds;
        this.fitness = (hydrophobicBonds + 1) / (overlappings + 1);

        System.out.println("Fitness: " + this.fitness);

        return this.fitness;
    }

    public void visualize() {
        int minPositionX = 0;
        int minPositionY = 0;

        for (Position position : positions) {
            if (position.getX() < minPositionX) {
                minPositionX = position.getX();
            }
            if (position.getY() < minPositionY) {
                minPositionY = position.getY();
            }
        }

        int offsetX = minPositionX < 0 ? -minPositionX : 0;
        int offsetY = minPositionY < 0 ? -minPositionY : 0;

        int maxPositionX = 0;
        int maxPositionY = 0;

        for (Position position : positions) {
            int adjustedX = position.getX() + offsetX;
            int adjustedY = position.getY() + offsetY;

            if (adjustedX > abs(maxPositionX)) {
                maxPositionX = adjustedX;
            }
            if (adjustedY > abs(maxPositionY)) {
                maxPositionY = adjustedY;
            }
        }

        int width = maxPositionX * 200 + 100;
        int height = maxPositionY * 200 + 100;

        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // Get Graphics2D object
        Graphics2D g2d = bufferedImage.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Set background color
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        for (int i = 0; i < positions.length; i++) {
            int x = (positions[i].getX() + offsetX) * 200 + 25;
            int y = (maxPositionY - (positions[i].getY() + offsetY)) * 200 + 25;

            g2d.setColor(Color.BLACK);

            if (types[i] == Type.H) {
                g2d.fillOval(x, y, 50, 50);
                g2d.setColor(Color.WHITE);
            } else {
                g2d.drawOval(x, y, 50, 50);
            }

            g2d.setFont(new Font("Arial", Font.PLAIN, 20));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(Integer.toString(i));
            int textHeight = fm.getAscent();
            g2d.drawString(Integer.toString(i), x + (50 - textWidth) / 2, y + (50 + textHeight) / 2);

            g2d.setColor(Color.BLACK);

            switch (directions[i]) {
                case NORTH -> g2d.drawLine(x + 25, y, x + 25, y - 150);
                case EAST -> g2d.drawLine(x + 50, y + 25, x + 200, y + 25);
                case SOUTH -> g2d.drawLine(x + 25, y + 50, x + 25, y + 200);
                case WEST -> g2d.drawLine(x, y + 25, x - 150, y + 25);
                case NONE -> {
                }
            }
        }

        g2d.dispose();

        String fileName = "folding.png";
        File file = new File(fileName);

        try {
            ImageIO.write(bufferedImage, "png", file);

            System.out.println("Image saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(0);
        }
    }

    public int getLength() {
        return directions.length;
    }

    public void getPositions(int i) {
        System.out.println("Position " + i + ": " + positions[i].getX() + ", " + positions[i].getY());
    }

    public double getFitness() {
        return fitness;
    }

    public double getOverlappings() {
        return overlappings;
    }

    public double getHydrophobicBonds() {
        return hydrophobicBonds;
    }
}
