import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/place.dart';

class ApiService {
  static const String baseUrl = 'http://localhost:8080/api';

  static Future<List<Place>> getAllPlace() async {
    try {
      final response = await http.get(Uri.parse('$baseUrl/getAllPlace'));

      if (response.statusCode == 200) {
        List<dynamic> data = json.decode(response.body);
        return data.map((json) => Place.fromJson(json)).toList();
      } else {
        throw Exception('Failed to load places');
      }
    } catch (e) {
      throw Exception('Error: $e');
    }
  }
}
