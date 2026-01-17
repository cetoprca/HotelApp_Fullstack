import 'dart:convert';

import 'package:flutter/material.dart';
import 'package:hotel_app_flutter/Hotel.dart';
import 'package:http/http.dart';

import 'package:provider/provider.dart';

void main() {
  runApp(
    ChangeNotifierProvider(
      create: (context) => HotelProvider(),
      child: MyApp(),
    ),
  );
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(home: HotelList());
  }
}

class HotelList extends StatelessWidget {
  const HotelList({super.key});

  @override
  Widget build(BuildContext context) {
    final provider = context.watch<HotelProvider>();

    if (provider.loading) {
      return Scaffold(
        body: Center(
          child: CircularProgressIndicator(),
        ),
      );
    }

    final hoteles = provider.hoteles;

    return Scaffold(
      body: Container(
        padding: EdgeInsets.all(10),
        child: ListView.builder(
          itemCount: hoteles.length,
          itemBuilder: (context, index) {
            Hotel hotel = hoteles[index];

            return ListTile(
              title: Card(
                child: Column(
                  children: [
                    Text("${hotel.nombre} | ${hotel.categoria}"),
                    Text(hotel.descripcion),
                  ],
                ),
              ),
            );
          },
        ),
      ),
    );
  }
}

class HotelProvider extends ChangeNotifier {
  List<Hotel> _hoteles = [];
  bool loading = true;

  List<Hotel> get hoteles => _hoteles;

  HotelProvider() {
    getAllHotels();
  }

  void getAllHotels() async {
    loading = true;
    notifyListeners();

    // Cambia a http si estás en Flutter Web
    Uri uri = Uri.http("localhost:8081", "/api/hotel");

    try {
      Response response = await get(uri);

      if (response.statusCode == 200) {
        List<dynamic> jsonBody = jsonDecode(response.body);

        _hoteles = jsonBody.map((json) {
          return Hotel(
            json["id"],
            json["nombre"],
            json["descripcion"],
            json["categoria"],
            json["localidad"],
            json["piscina"],
          );
        }).toList();
      } else {
        print("Something went wrong trying to get the hotel list");
        print(response.statusCode);
        print(response.body);
      }
    } catch (e) {
      print("Error al obtener hoteles: $e");
    }

    loading = false;
    notifyListeners();
  }
}