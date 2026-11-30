# Weather App
Displays weather information for any location within the United States.

<img width="1600" height="900" alt="weather-app-1" src="https://github.com/user-attachments/assets/699781ef-28e7-4b28-8283-6082545fedec" />
<img width="1600" height="900" alt="weather-app-2" src="https://github.com/user-attachments/assets/8c4b1341-4fab-44f8-b016-bb3a80c52154" />

## Table of Contents
- [Overview](#overview)
- [Demo](#demo)
- [Tools](#tools)
- [Development](#development)
- [Download](#download)

## Overview
Here's how the app finds and displays data. First, it takes the location input by the user and turns it into a latitude and longitude. Then, that's used to figure out where in the forecast grid the location is in order to retrieve the weather information for that area. The data is
then stored and displayed by the app via two pages: a main page with the current temperature and a short description and a secondary page with more detailed information for the next 3 days. The main page, of course, also allows the user to change the current location to see the weather for other places in the U.S.

## Demo
[![WeatherApp1.0Demo](https://github.com/user-attachments/assets/ce4579a2-10c2-4f37-b3b1-db2101ff1d2a)](https://youtu.be/MaMJ9eOfYVY)

## Tools
- **[Nominatim API](https://nominatim.org/)**: used to turn user input into latitude and longitude
- **[National Weather Service API](https://www.weather.gov/documentation/services-web-api)**: used to turn the above latitude and longitude into forecast gridpoints to access weather information
- **Java/JavaFX**: used for the functionality and GUI of the app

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

Windows/Mac downloads might be available... at some point...

[deb]: https://github.com/bjimen/WeatherApp/releases/download/1.0/weatherapp_1.0_amd64.deb
[fed]: https://github.com/bjimen/WeatherApp/releases/download/1.0/weatherapp-1.0-1.x86_64.rpm
