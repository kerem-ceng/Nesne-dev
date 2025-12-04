const readline = require("readline");

let hazirIDler = [11,22,33,44,55,66,77,88,99];
let idIndex = 0;

function yeniID(){
    let id = hazirIDler[idIndex].toString();
    idIndex++;
    return id;
}

class KuantumCokusuException extends Error {}

class KuantumNesnesi {
    constructor() {
        this.ID = null;
        this._stabilite = 100;
    }

    get Stabilite() {
        return this._stabilite;
    }

    set Stabilite(v) {
        if (v > 100) this._stabilite = 100;
        else if (v < 0) this._stabilite = 0;
        else this._stabilite = v;
    }

    AnalizEt() {}

    DurumBilgisi() {
        return `${this.ID} | Stabilite: ${this.Stabilite}`;
    }

    StabiliteKontrol() {
        if (this.Stabilite <= 0)
            throw new KuantumCokusuException(`${this.ID} patladı!`);
    }
}

class VeriPaketi extends KuantumNesnesi {
    AnalizEt() {
        this.Stabilite -= 5;
        console.log("Veri içeriği okundu.");
        this.StabiliteKontrol();
    }
}

class KaranlikMadde extends KuantumNesnesi {
    AnalizEt() {
        this.Stabilite -= 15;
        console.log("Karanlık madde analiz edildi.");
        this.StabiliteKontrol();
    }
    AcilDurumSogutmasi() {
        this.Stabilite += 50;
    }
}

class AntiMadde extends KuantumNesnesi {
    AnalizEt() {
        this.Stabilite -= 25;
        console.log("Evrenin dokusu titriyor...");
        this.StabiliteKontrol();
    }
    AcilDurumSogutmasi() {
        this.Stabilite += 50;
    }
}

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function soru(txt){
    return new Promise(res=>rl.question(txt,ans=>res(ans)));
}

async function main(){
    let envanter = [];

    try {
        while(true){
            console.log("\n1. Yeni Nesne Ekle");
            console.log("2. Listele");
            console.log("3. Analiz Et");
            console.log("4. Soğutma");
            console.log("5. Çıkış");

            let sec = await soru("Seçim: ");

            if(sec==="1"){
                let t = Math.floor(Math.random()*3)+1;
                let n;

                if(t===1) n = new VeriPaketi();
                else if(t===2) n = new KaranlikMadde();
                else n = new AntiMadde();

                n.ID = yeniID();
                n.Stabilite = 100;

                envanter.push(n);
                console.log(n.ID,"eklendi.");
            }
            else if(sec==="2"){
                envanter.forEach(x=>console.log(x.DurumBilgisi()));
            }
            else if(sec==="3"){
                let id = await soru("ID: ");
                let nesne = envanter.find(x=>x.ID===id);
                if(nesne) nesne.AnalizEt();
            }
            else if(sec==="4"){
                let id = await soru("ID: ");
                let nesne = envanter.find(x=>x.ID===id);

                if(nesne && typeof nesne.AcilDurumSogutmasi==="function")
                    nesne.AcilDurumSogutmasi();
                else
                    console.log("Bu nesne soğutulamaz!");
            }
            else if(sec==="5"){
                process.exit(0);
            }
        }
    }
    catch(err){
        if(err instanceof KuantumCokusuException){
            console.log("SİSTEM ÇÖKTÜ! TAHLİYE BAŞLATILIYOR...");
            console.log(err.message);
        }
    }
}

main();
