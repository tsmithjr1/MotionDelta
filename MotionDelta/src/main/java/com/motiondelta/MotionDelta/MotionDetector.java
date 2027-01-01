package com.motiondelta.MotionDelta;

import org.bytedeco.opencv.opencv_core.*;
import org.bytedeco.opencv.global.opencv_core;
import org.bytedeco.opencv.global.opencv_imgproc;
import static org.bytedeco.opencv.global.opencv_imgproc.*;


public class MotionDetector {
	private int motionThreshold;
	private int deltaThreshold;
	private int blurSize;
	private int dilationSize;
	private int lastMotionIntensity;
	
	
	public MotionDetector(int motionThreshold, int deltaThreshold, int blurSize, int dilationSize) {
		
		// Validates motion detection configuration parameters
		if (blurSize <= 0) {
			throw new IllegalArgumentException("Blur size must be greater than zero");
		}
		
		if (blurSize % 2 == 0) {
			throw new IllegalArgumentException("Blur size must be an odd number");
			
		}
		
		if (dilationSize <= 0) {
			throw new IllegalArgumentException("Dilation size must be greater than 0");
		}
		
		if (deltaThreshold < 0 || deltaThreshold > 255) {
			throw new IllegalArgumentException("Delta threshold must be between 0 and 255");
		}

		if (motionThreshold < 0) {
			throw new IllegalArgumentException("Motion threshold must be nonnegative");
		}
		
		// Storing configuration values
		this.motionThreshold = motionThreshold;
		this.deltaThreshold = deltaThreshold;
		this.blurSize = blurSize;
		this.dilationSize = dilationSize;
		
		// Initializing internal state
		this.lastMotionIntensity = 0;
		
	}
	
	public int getMotionThreshold() {
		return motionThreshold;
	}

	public void setMotionThreshold(int motionThreshold) {
		if (motionThreshold < 0) {
			throw new IllegalArgumentException("Motion threshold must be nonnegative");
		}
		
		this.motionThreshold = motionThreshold;
	}

	public int getDeltaThreshold() {
		return deltaThreshold;
	}

	public void setDeltaThreshold(int deltaThreshold) {
		if (deltaThreshold < 0 || deltaThreshold > 255) {
			throw new IllegalArgumentException("Delta threshold must be between 0 and 255");
		}
		
		this.deltaThreshold = deltaThreshold;
	}

	public int getBlurSize() {
		return blurSize;
	}

	public void setBlurSize(int blurSize) {
		if (blurSize <= 0) {
			throw new IllegalArgumentException("Blur size must be greater than zero");
		}
		
		if (blurSize % 2 == 0) {
			throw new IllegalArgumentException("Blur size must be an odd number");
		}
			
		this.blurSize = blurSize;
	}

	public int getDilationSize() {
		return dilationSize;
	}

	public void setDilationSize(int dilationSize) {
		if (dilationSize <= 0) { 
			throw new IllegalArgumentException("Dilation size must be greater than 0");
		}
		this.dilationSize = dilationSize;
	}

	public int getLastMotionIntensity() {
		return lastMotionIntensity;
	}

	// Detects motion by analyzing differences between two frames
	// Expects two OpenCV Mat Objects: a current and a previous frame
	// Determines motion using gray scale conversion, blurring, frame differencing,
	// thresholding, and counting significant pixel changes
	public boolean detectMotion(Mat previousImage, Mat currentImage) {
		
		// Converting both frames to grayscale
		Mat grayscalePrevious = new Mat();
		Mat grayscaleCurrent = new Mat();
		opencv_imgproc.cvtColor(previousImage, grayscalePrevious, COLOR_BGR2GRAY);
		opencv_imgproc.cvtColor(currentImage, grayscaleCurrent, COLOR_BGR2GRAY);
		
		// Reducing noise using Gaussian blur
		opencv_imgproc.GaussianBlur(grayscalePrevious, grayscalePrevious, new Size(blurSize, blurSize), 0);
		opencv_imgproc.GaussianBlur(grayscaleCurrent, grayscaleCurrent, new Size(blurSize, blurSize), 0);
		
		// Computing absolute difference between frames
		Mat pixelDifference = new Mat();
		opencv_core.absdiff(grayscalePrevious, grayscaleCurrent, pixelDifference);
		
		
		// Applying binary threshold to isolate areas of motion
		Mat thresholdedMask = new Mat();
		opencv_imgproc.threshold(pixelDifference, thresholdedMask, deltaThreshold, 255.0, THRESH_BINARY);
		
		// Strengthening areas of motion by dilating the mask
		Mat dilatedMask = new Mat();
		opencv_imgproc.dilate(
				thresholdedMask, 
				dilatedMask,
				opencv_imgproc.getStructuringElement(
						opencv_imgproc.MORPH_RECT,
						new Size(dilationSize, dilationSize)));
					
		// Counting white pixels to determine motion presence
		int whitePixelCount = opencv_core.countNonZero(dilatedMask);
		
		// Stores the number of pixels for later retrieval
		lastMotionIntensity = whitePixelCount;
		
		// Motion is detected if white pixel count exceeds threshold
		return whitePixelCount > motionThreshold;
		
	}


}


