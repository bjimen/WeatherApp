# Weather App
Displays weather information for any location within the United States.

<img width="1600" height="900" alt="weather-app-1" src="https://github.com/user-attachments/assets/699781ef-28e7-4b28-8283-6082545fedec" />
<img width="1600" height="900" alt="weather-app-2" src="https://github.com/user-attachments/assets/8c4b1341-4fab-44f8-b016-bb3a80c52154" />

## Table of Contents
- [Overview](#overview)
- [Demo](#demo)
- [Development](#development)
- [Download](#download)

## Overview
First, it calls on the [Nominatim API](https://nominatim.org/) with the input given by the user to find the latitude and longitude of the
given location. Then, it uses the [National Weather Service API](https://www.weather.gov/documentation/services-web-api) to retrieve weather
information in a 2.5km area around the provided location. I used **Java** and **JavaFX** for the functionality and GUI of the app. The current
temperature and a short description of the weather is given on a main page while more detailed information for the next 3 days is given in a
secondary page.

## Demo

## Development
Before I started coding this project, I made a wireframe on Figma to have an idea of how I wanted the app to look:
<img width="6300" height="3897" alt="weather-app-wireframe" src="https://github.com/user-attachments/assets/a305688b-2525-482f-8704-7141eff8a120" />

I also made some scene trees to map out how I was going to structure the JavaFX objects:
<img width="6534" height="2000" alt="weather-app-scene-trees" src="https://github.com/user-attachments/assets/c1676d24-1092-4c2c-bb6a-7394a82be8b3" />

As you might be able to tell, the third page with hourly weather data for each day was scrapped because of time constraints attached to the
project.

## Download
|        Linux       |
|--------------------|
|[Debian/Ubuntu][deb]|
|[RedHat/Fedora][fed]|

[deb]: https://github.com/bjimen/WeatherApp/releases/download/1.0/weatherapp_1.0_amd64.deb
[fed]: https://github.com/bjimen/WeatherApp/releases/download/1.0/weatherapp-1.0-1.x86_64.rpm
