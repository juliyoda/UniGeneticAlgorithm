import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Math.abs;

public class Folding implements Cloneable {
    private Direction[] directions;
    private Position[] positions;

    private double fitness;
    private double overlappings;
    private double hydrophobicBonds;

    public Folding(Direction[] randomDirections, int length) {
        this.directions = new Direction[length];
        this.positions = new Position[length];

        this.fitness = 0;

        updatePositions(randomDirections);
    }

    @Override
    public Folding clone() {
        try {
            Folding cloned = (Folding) super.clone();

            cloned.directions = directions.clone();
            cloned.positions = new Position[positions.length];
            for (int i = 0; i < positions.length; i++) {
                cloned.positions[i] = new Position(positions[i].x(), positions[i].y());
            }

            cloned.fitness = fitness;

            return cloned;

        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public double fitness(AminoAcidSequence aminoAcidSequence) {
        Type[] sequence = aminoAcidSequence.getSequence();

        double hydrophobicBonds = 0;
        double overlappings = 0;

        Position checkPoint;

        for (int i = 0; i < directions.length - 1; i++) {
            for (int j = i + 2; j < directions.length; j++) {
                checkPoint = positions[j];

                int distance = positions[i].distance(checkPoint);

                if(distance > 1) {
                    j += distance - 2;
                    continue;
                }

                if(distance == 0) {
                    overlappings++;
                } else if (distance == 1 && sequence[i] == Type.H && sequence[j] == Type.H) {
                    hydrophobicBonds++;
                }
            }
        }

        this.overlappings = overlappings;
        this.hydrophobicBonds = hydrophobicBonds;
        this.fitness = (hydrophobicBonds + 1) / Math.pow((overlappings + 1), 2);

        return this.fitness;
    }

    public void mutate(int geneToMutate) {
        StringBuilder binary = getBinaryGenotype();

        if (binary.charAt(geneToMutate) == '0') {
            binary.setCharAt(geneToMutate, '1');
        } else {
            binary.setCharAt(geneToMutate, '0');
        }

        binaryToDirectionEnum(binary);

        updatePositions(directions);

        fitness = 0;
    }

    public String getCutLeftSide(int cutPoint) {
        StringBuilder binary = getBinaryGenotype();

        return binary.substring(0, cutPoint);
    }

    public void crossover(String leftSideOtherCandidate, int cutPoint) {
        StringBuilder binary = getBinaryGenotype();

        binary.replace(0, cutPoint, leftSideOtherCandidate);

        binaryToDirectionEnum(binary);

        updatePositions(this.directions);

        fitness = 0;
    }

    public void visualize(String fileName, AminoAcidSequence aminoAcidSequence) {
        Type[] sequence = aminoAcidSequence.getSequence();

        int minPositionX = 0;
        int minPositionY = 0;

        for (Position position : positions) {
            if (position.x() < minPositionX) {
                minPositionX = position.x();
            }
            if (position.y() < minPositionY) {
                minPositionY = position.y();
            }
        }

        int offsetX = minPositionX < 0 ? -minPositionX : 0;
        int offsetY = minPositionY < 0 ? -minPositionY : 0;

        int maxPositionX = 0;
        int maxPositionY = 0;

        for (Position position : positions) {
            int adjustedX = position.x() + offsetX;
            int adjustedY = position.y() + offsetY;

            if (adjustedX > abs(maxPositionX)) {
                maxPositionX = adjustedX;
            }
            if (adjustedY > abs(maxPositionY)) {
                maxPositionY = adjustedY;
            }
        }

        int width = maxPositionX * 200 + 250;
        int height = maxPositionY * 200 + 250;

        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // Get Graphics2D object
        Graphics2D g2d = bufferedImage.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Set background color
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, width, height);

        Map<Position, List<Integer>> positionMap = new HashMap<>();

        for (int i = 0; i < positions.length; i++) {
            Position pos = positions[i];
            positionMap.computeIfAbsent(pos, k -> new ArrayList<>()).add(i);
        }

        int baseX;
        int baseY;

        for (Map.Entry<Position, List<Integer>> entry : positionMap.entrySet()) {
            Position position = entry.getKey();
            List<Integer> aminoAcids = entry.getValue();

            int aminoAcidsOverlappings = aminoAcids.size();

            baseX = (position.x() + offsetX) * 200 + 25;
            baseY = (maxPositionY - (position.y() + offsetY)) * 200 + 25;

            int stackOffsetX = 5; // Horizontal offset for stacking
            int stackOffsetY = 5; // Vertical offset for stacking

            for (int j = 0; j < aminoAcidsOverlappings; j++) {
                int x = baseX + j * stackOffsetX;
                int y = baseY + j * stackOffsetY;

                int newGridSize = 100 - (aminoAcidsOverlappings - 1) * 5; // Reduce size based on total overlaps

                int aminoAcidNumber = aminoAcids.get(j);

                if (sequence[aminoAcidNumber] == Type.H) {
                    g2d.setColor(Color.BLACK);
                    g2d.fillRect(x, y, newGridSize, newGridSize);
                } else {
                    g2d.setColor(Color.GRAY);
                    g2d.fillRect(x, y, newGridSize, newGridSize);
                }

                g2d.setColor(Color.BLACK);

                switch (directions[aminoAcidNumber]) {
                    case NORTH -> g2d.drawLine(baseX + 50, baseY, baseX + 50, baseY - 100);
                    case EAST -> g2d.drawLine(baseX + 100, baseY + 50, baseX + 200, baseY + 50);
                    case SOUTH -> g2d.drawLine(baseX + 50, baseY + 100, baseX + 50, baseY + 200);
                    case WEST -> g2d.drawLine(baseX, baseY + 50, baseX - 100, baseY + 50);
                    case NONE -> {
                    }
                }
            }

            g2d.setColor(Color.WHITE);

            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(aminoAcids.toString());
            int textHeight = fm.getAscent();
            String text = entry.getValue().toString();

            g2d.drawString(text, baseX + (100 - textWidth) / 2, baseY + (100 + textHeight) / 2);
        }

        String overlaps = "Overlaps: " + this.overlappings;
        String bonds = "Hydrophobic Bonds: " + this.hydrophobicBonds;
        String fitness = "Fitness: " + this.fitness;

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.PLAIN, 15));

        g2d.drawString(fitness, 10, height - 20);
        g2d.drawString(bonds, 10, height - 40);
        g2d.drawString(overlaps, 10, height - 60);

        g2d.dispose();

        File file = new File(fileName);

        try {
            ImageIO.write(bufferedImage, "png", file);

            System.out.println("Image saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(0);
        }
    }

    private StringBuilder getBinaryGenotype() {
        StringBuilder binary = new StringBuilder();

        for (int i = 0; i < directions.length; i++) {
            switch (directions[i]) {
                case NORTH -> binary.append("00");
                case EAST -> binary.append("01");
                case SOUTH -> binary.append("11");
                case WEST -> binary.append("10");
                case NONE -> binary.append("NN");
            }
        }
        return binary;
    }

    private void binaryToDirectionEnum(StringBuilder binary) {
        for (int i = 0; i < directions.length; i++) {
            switch (binary.substring(i * 2, i * 2 + 2)) {
                case "00" -> directions[i] = Direction.NORTH;
                case "01" -> directions[i] = Direction.EAST;
                case "11" -> directions[i] = Direction.SOUTH;
                case "10" -> directions[i] = Direction.WEST;
                case "NN" -> directions[i] = Direction.NONE;
            }
        }
    }

    private void updatePositions(Direction[] randomDirections) {
        Position position = new Position(0, 0);

        for (int i = 0; i < directions.length; i++) {
            this.directions[i] = randomDirections[i];

            if (i != 0) {
                position = switch (this.directions[i - 1]) {
                    case NORTH -> new Position(position.x(), position.y() + 1);
                    case EAST -> new Position(position.x() + 1, position.y());
                    case SOUTH -> new Position(position.x(), position.y() - 1);
                    case WEST -> new Position(position.x() - 1, position.y());
                    case NONE -> null;
                };
            }
            this.positions[i] = position;
        }
    }

    public int getLength() {
        return directions.length;
    }

    public void getPositions(int i) {
        System.out.println("Position " + i + ": " + positions[i].x() + ", " + positions[i].y());
    }

    public double getFitness(AminoAcidSequence aminoAcidSequence) {
        if (fitness == 0) {
            return fitness(aminoAcidSequence);
        }
        return fitness;
    }

    public double getOverlappings() {
        return overlappings;
    }

    public double getHydrophobicBonds() {
        return hydrophobicBonds;
    }
}
