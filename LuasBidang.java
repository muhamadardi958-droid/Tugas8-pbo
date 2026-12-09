
package Tugas8;

public class LuasBidang {
  
    int lebarDalam;
    int tinggiDalam;
    int lebarLuar;
    int tambahanTinggi;

    public LuasBidang(int lebarDalam, int tinggiDalam,
                      int lebarLuar, int tambahanTinggi) {
        this.lebarDalam = lebarDalam;
        this.tinggiDalam = tinggiDalam;
        this.lebarLuar = lebarLuar;
        this.tambahanTinggi = tambahanTinggi;
    }

    public int hitungLuas() {
        int tinggiLuar = tinggiDalam + tambahanTinggi;

        int luasLuar = lebarLuar * tinggiLuar;
        int luasDalam = lebarDalam * tinggiDalam;

        return luasLuar - luasDalam;
    }
}

