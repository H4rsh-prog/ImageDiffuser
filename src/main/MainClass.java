package main;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class MainClass {
	public static void main(String args[]) {
		try {
			BufferedImage buffer = ImageIO.read(new File("C:\\Users\\User\\Pictures\\18020050.png"));
			buffer = new ImageDiffuser().changeAspect(buffer, 40, 40);
			int[][] dist = new ImageDiffuser().createDistribution(buffer);
			int y = dist.length;
			int x = dist[0].length;
			for(int Y = 0;Y<y;Y++) {
				for(int X=0;X<x;X++) {
					System.out.print(dist[Y][X]);
				}
				System.out.println();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
