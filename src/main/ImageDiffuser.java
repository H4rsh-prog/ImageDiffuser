package main;

import java.awt.Color;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

public class ImageDiffuser {
	BufferedImage imgInputSrc = null;
	BufferedImage imgInputDst = null;
	BufferedImage imgOutput = null;
	int[][] distributionTableSrc = null;
	int[][] distributionTableDst = null;
	int[][] distributionTableDiff = null;
	void changeInput(BufferedImage bufferSrc, BufferedImage bufferDst) {
		this.imgInputSrc = changeAspect(bufferSrc, bufferDst.getWidth(), bufferDst.getHeight());
		this.imgInputDst = bufferDst;
		this.distributionTableSrc = createDistribution(this.imgInputSrc);
		this.distributionTableDst = invertDistribution(createDistribution(this.imgInputDst));
	}
	int[][] CalcDifferenceMatrix() {
		int Y = this.distributionTableSrc.length;
		int X = this.distributionTableSrc[0].length;
		this.distributionTableDiff = new int[Y][X];
		for(int y=0;y<Y;y++) {
			for(int x=0;x<X;x++) {
				this.distributionTableDiff[y][x] = this.distributionTableSrc[y][x] - this.distributionTableDst[y][x];
			}
		}
		return this.distributionTableDiff;
	}
	int[][] invertDistribution(int[][] distribution){
		int Y = distribution.length;
		int X = distribution[0].length;
		for(int y=0;y<Y;y++) {
			for(int x=0;x<X;x++) {
				int dist = distribution[y][x];
				distribution[y][x] = (dist>0)?0-Math.abs(dist):Math.abs(dist);
			}
		}
		return distribution;
	}
	int[][] createDistribution(BufferedImage buffer){
		int lenX = buffer.getWidth();
		int lenY = buffer.getHeight();
		int distBuffer[][] = new int[lenY][lenX];
		for(int y=0;y<lenY;y++) {
			for(int x=0;x<lenX;x++) {
				Color col = new Color(buffer.getRGB(x, y));
				int grayVal = (int) ((col.getRed() * 0.21) + (col.getGreen() * 0.72) + (col.getBlue() * 0.07));
				distBuffer[y][x] = grayVal - 128;
			}
		}
		return distBuffer;
	}
	BufferedImage changeAspect(BufferedImage buffer, int Width, int Height) {
		BufferedImage newBuffer = new BufferedImage(Width, Height, buffer.getType());
        double ScaleX = (double) Width/ (double) buffer.getWidth();
        double ScaleY = (double) Height/ (double) buffer.getHeight();
        AffineTransform afTrans = new AffineTransform();
        afTrans.scale(ScaleX, ScaleY);
        AffineTransformOp afTransOp = new AffineTransformOp(afTrans, AffineTransformOp.TYPE_BILINEAR);
        return afTransOp.filter(buffer, newBuffer);
	}
}