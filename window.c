#include "raylib.h"

int main() {
    InitWindow(600, 600, "BMW Logo");

    while (!WindowShouldClose()) {
        BeginDrawing();
        ClearBackground(RAYWHITE);

        // Outer black circle
        DrawCircle(300, 300, 150, BLACK);

        // Inner white circle
        DrawCircle(300, 300, 130, WHITE);

        // Blue quadrants
        DrawCircleSector((Vector2){300,300}, 120, 0, 90, 100, BLUE);
        DrawCircleSector((Vector2){300,300}, 120, 180, 270, 100, BLUE);

        // Cross lines
        DrawLine(300, 180, 300, 420, BLACK);
        DrawLine(180, 300, 420, 300, BLACK);

        DrawText("BMW", 255, 110, 35, WHITE);

        EndDrawing();
    }

    CloseWindow();
    return 0;
}