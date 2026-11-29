import javafx.application.Application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import weather.Period;
import weather.WeatherAPI;
import java.util.ArrayList;
import javafx.scene.control.TextField;
import javafx.scene.Node;

public class JavaFX extends Application {
	Scene mainPage, threeDayForecast;
	BorderPane bpMainPage, bpForecast;
	GridPane gpForecast;
	StackPane spDayBlock1, spDayBlock2, spDayBlock3;
	VBox vbMainPage, vbDayBlock1, vbDayBlock2, vbDayBlock3;
	HBox hbLocation;
	Text txtLocation, shortDesc, temperature, dayTitle1, nightTitle1, dayTitle2, nightTitle2, dayTitle3, nightTitle3, day1, day2, day3, dayTemp1, nightTemp1, dayTemp2, nightTemp2, dayTemp3, nightTemp3, dayWindSpeed1, nightWindSpeed1, dayWindSpeed2, nightWindSpeed2, dayWindSpeed3, nightWindSpeed3, dayWindDir1, nightWindDir1, dayWindDir2, nightWindDir2, dayWindDir3, nightWindDir3;
	Button btForecast, btBack;
	Image imWeatherIcon, imDayBlock;
	ImageView ivWeatherIcon, ivDayBlock1, ivDayBlock2, ivDayBlock3;
	TextField location;

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.setTitle("Weather App");
		ArrayList<Period> forecast = OSM.getCoords("Chicago");

		location = new TextField("Chicago");
		location.setStyle("-fx-font-size: 15; -fx-fill: white;");
		location.setMaxWidth(150);
		location.setOnAction(e->{
			ArrayList<Period> newForecast = OSM.getCoords(location.getText());
			if (newForecast == null){
				location.setText("Invalid Location!");
			} else {
				createAll(newForecast, location, primaryStage);
			}
		});

		createAll(forecast, location, primaryStage);
	}

	public void createAll(ArrayList<Period> forecast, TextField location, Stage primaryStage) {
		String time;
		int offset;
		if (forecast.get(0).isDaytime) {
			time = "day";
			offset = 0;
		} else {
			time = "night";
			offset = 1;
		}

		/// Main Page
		txtLocation = createText("Location: ", "-fx-font-size: 18; -fx-fill: white;");
		hbLocation = new HBox(txtLocation, location);
		hbLocation.setAlignment(Pos.CENTER);

		shortDesc = createText(forecast.get(0).shortForecast, "-fx-font-size: 20; -fx-fill: white;");
		temperature = createText(String.valueOf(forecast.get(0).temperature) + "°F", "-fx-font-size: 30; -fx-fill: white;");

		String icon = parseIcon(forecast.get(0).icon);
		try {
			imWeatherIcon = new Image(icon + ".png");
		} catch (RuntimeException e) {
			imWeatherIcon = new Image(forecast.get(0).icon);
		}
		ivWeatherIcon = new ImageView(imWeatherIcon);

		btForecast = new Button("3-Day Forecast");
		btForecast.setOnAction(e->{primaryStage.setScene(threeDayForecast);});

		vbMainPage = createVBox(Pos.CENTER, 4, hbLocation, shortDesc, ivWeatherIcon, temperature);

		bpMainPage = new BorderPane();
		bpMainPage.setPadding(new Insets(37.5));
		bpMainPage.setCenter(vbMainPage);
		bpMainPage.setBottom(btForecast);
		bpMainPage.setAlignment(btForecast, Pos.BOTTOM_RIGHT);
		bpMainPage.setBackground(new Background(new BackgroundImage(new Image(time + "/bg.png"), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));

		/// 3-Day Forecast
		if (forecast.get(0).isDaytime) {
			dayTitle1 = createText("Day", "-fx-font-size: 15; -fx-fill: white;");
			dayTemp1 = createText("  Temperature: " + String.valueOf(forecast.get(0).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
			dayWindSpeed1 = createText("  Wind speed: " + forecast.get(0).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
			dayWindDir1 = createText("  Wind direction: " + forecast.get(0).windDirection, "-fx-font-size: 15; -fx-fill: white;");
		}
		day1 = createText(forecast.get(0).name, "-fx-font-size: 18; -fx-fill: white;");
		nightTitle1 = createText("Night", "-fx-font-size: 15; -fx-fill: white;");
		nightTemp1 = createText("  Temperature: " + String.valueOf(forecast.get(1-offset).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
		nightWindSpeed1 = createText("  Wind speed: " + forecast.get(1-offset).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
		nightWindDir1 = createText("  Wind direction: " + forecast.get(1-offset).windDirection, "-fx-font-size: 15; -fx-fill: white;");
		day2 = createText(forecast.get(2-offset).name, "-fx-font-size: 18; -fx-fill: white;");
		dayTitle2 = createText("Day", "-fx-font-size: 15; -fx-fill: white;");
		nightTitle2 = createText("Night", "-fx-font-size: 15; -fx-fill: white;");
		dayTemp2 = createText("  Temperature: " + String.valueOf(forecast.get(2-offset).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
		dayWindSpeed2 = createText("  Wind speed: " + forecast.get(2-offset).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
		dayWindDir2 = createText("  Wind direction: " + forecast.get(2-offset).windDirection, "-fx-font-size: 15; -fx-fill: white;");
		nightTemp2 = createText("  Temperature: " + String.valueOf(forecast.get(3-offset).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
		nightWindSpeed2 = createText("  Wind speed: " + forecast.get(3-offset).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
		nightWindDir2 = createText("  Wind direction: " + forecast.get(3-offset).windDirection, "-fx-font-size: 15; -fx-fill: white;");
		day3 = createText(forecast.get(4-offset).name, "-fx-font-size: 18; -fx-fill: white;");
		dayTitle3 = createText("Day", "-fx-font-size: 15; -fx-fill: white;");
		nightTitle3 = createText("Night", "-fx-font-size: 15; -fx-fill: white;");
		dayTemp3 = createText("  Temperature: " + String.valueOf(forecast.get(4-offset).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
		dayWindSpeed3 = createText("  Wind speed: " + forecast.get(4-offset).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
		dayWindDir3 = createText("  Wind direction: " + forecast.get(4-offset).windDirection, "-fx-font-size: 15; -fx-fill: white;");
		nightTemp3 = createText("  Temperature: " + String.valueOf(forecast.get(5-offset).temperature) + "°F", "-fx-font-size: 15; -fx-fill: white;");
		nightWindSpeed3 = createText("  Wind speed: " + forecast.get(5-offset).windSpeed, "-fx-font-size: 15; -fx-fill: white;");
		nightWindDir3 = createText("  Wind direction: " + forecast.get(5-offset).windDirection, "-fx-font-size: 15; -fx-fill: white;");

		imDayBlock = new Image(time + "/day_block.png");
		ivDayBlock1 = new ImageView(imDayBlock);
		ivDayBlock2 = new ImageView(imDayBlock);
		ivDayBlock3 = new ImageView(imDayBlock);

		btBack = new Button("Back");
		btBack.setOnAction(e->{primaryStage.setScene(mainPage);});

		if (forecast.get(0).isDaytime) {
			vbDayBlock1 = createVBox(Pos.CENTER_LEFT, 12, dayTitle1, dayTemp1, dayWindSpeed1, dayWindDir1, nightTitle1, nightTemp1, nightWindSpeed1, nightWindDir1);
		} else {
			vbDayBlock1 = createVBox(Pos.CENTER_LEFT, 12, nightTitle1, nightTemp1, nightWindSpeed1, nightWindDir1);
		}
		vbDayBlock2 = createVBox(Pos.CENTER_LEFT, 12, dayTitle2, dayTemp2, dayWindSpeed2, dayWindDir2, nightTitle2, nightTemp2, nightWindSpeed2, nightWindDir2);
		vbDayBlock3 = createVBox(Pos.CENTER_LEFT, 12, dayTitle3, dayTemp3, dayWindSpeed3, dayWindDir3, nightTitle3, nightTemp3, nightWindSpeed3, nightWindDir3);
		vbDayBlock1.setPadding(new Insets(10));
		vbDayBlock2.setPadding(new Insets(10));
		vbDayBlock3.setPadding(new Insets(10));

		spDayBlock1 = new StackPane();
		spDayBlock2 = new StackPane();
		spDayBlock3 = new StackPane();
		spDayBlock1.getChildren().addAll(ivDayBlock1, vbDayBlock1);
		spDayBlock2.getChildren().addAll(ivDayBlock2, vbDayBlock2);
		spDayBlock3.getChildren().addAll(ivDayBlock3, vbDayBlock3);

		gpForecast = new GridPane();
		gpForecast.add(day1, 0, 0); gpForecast.setHalignment(day1, HPos.CENTER);
		gpForecast.add(day2, 1, 0); gpForecast.setHalignment(day2, HPos.CENTER);
		gpForecast.add(day3, 2, 0); gpForecast.setHalignment(day3, HPos.CENTER);
		gpForecast.add(spDayBlock1, 0, 1);
		gpForecast.add(spDayBlock2, 1, 1);
		gpForecast.add(spDayBlock3, 2, 1);
		gpForecast.setAlignment(Pos.CENTER);
		gpForecast.setVgap(10); gpForecast.setHgap(15);

		bpForecast = new BorderPane();
		bpForecast.setPadding(new Insets(37.5));
		bpForecast.setCenter(gpForecast); bpForecast.setBottom(btBack);
		bpForecast.setAlignment(btBack, Pos.BOTTOM_RIGHT);
		bpForecast.setBackground(new Background(new BackgroundImage(new Image(time + "/bg.png"), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT)));

		threeDayForecast = new Scene(bpForecast, 800, 450);

		mainPage = new Scene(bpMainPage, 800, 450);
		primaryStage.setScene(mainPage);
		primaryStage.show();
	}

	private Text createText(String input, String style) {
		Text text = new Text(input);
		text.setStyle(style);
		return text;
	}

	private VBox createVBox(Pos alignment, double spacing, Node... children) {
		VBox vbox = new VBox(spacing, children);
		vbox.setAlignment(alignment);
		return vbox;
	}

	private String parseIcon(String iconLink) {
		String icon = "";
		int startIdx = iconLink.indexOf("land/") + 5;
		for (int i = startIdx; i < iconLink.length(); i++) {
			if (iconLink.charAt(i) == '?' || iconLink.charAt(i) == ',') {
				break;
			}
			icon += iconLink.charAt(i);
		}
		return icon;
	}
}
