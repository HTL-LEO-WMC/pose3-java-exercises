// Extension 1: the same greeting in C#, to compare the IL with the bytecode.
// Create the project with: dotnet new console -o hello-dotnet, then replace Program.cs with this file.
string name = args.Length > 0 ? args[0] : "World";
Console.WriteLine($"Hello, {name}!");
