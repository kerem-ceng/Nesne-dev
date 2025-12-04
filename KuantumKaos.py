import random

hazir_idler = [11, 22, 33, 44, 55, 66, 77, 88, 99]
id_index = 0

def yeni_id():
    global id_index
    idd = str(hazir_idler[id_index])
    id_index += 1
    return idd

class KuantumCokusuException(Exception):
    pass

class KuantumNesnesi:
    def __init__(self):
        self.ID = None
        self._stabilite = 100

    @property
    def Stabilite(self):
        return self._stabilite

    @Stabilite.setter
    def Stabilite(self, v):
        if v > 100:
            self._stabilite = 100
        elif v < 0:
            self._stabilite = 0
        else:
            self._stabilite = v

    def AnalizEt(self):
        raise NotImplementedError()

    def DurumBilgisi(self):
        return f"{self.ID} | Stabilite: {self.Stabilite}"

    def StabiliteKontrol(self):
        if self.Stabilite <= 0:
            raise KuantumCokusuException(f"{self.ID} patladı!")

class IKritik:
    def AcilDurumSogutmasi(self):
        pass

class VeriPaketi(KuantumNesnesi):
    def AnalizEt(self):
        self.Stabilite -= 5
        print("Veri içeriği okundu.")
        self.StabiliteKontrol()

class KaranlikMadde(KuantumNesnesi, IKritik):
    def AnalizEt(self):
        self.Stabilite -= 15
        print("Karanlık madde analiz edildi.")
        self.StabiliteKontrol()

    def AcilDurumSogutmasi(self):
        self.Stabilite += 50

class AntiMadde(KuantumNesnesi, IKritik):
    def AnalizEt(self):
        self.Stabilite -= 25
        print("Evrenin dokusu titriyor...")
        self.StabiliteKontrol()

    def AcilDurumSogutmasi(self):
        self.Stabilite += 50

def main():
    envanter = []

    try:
        while True:
            print("\n1. Yeni Nesne Ekle")
            print("2. Listele")
            print("3. Analiz Et")
            print("4. Soğutma")
            print("5. Çıkış")

            sec = input("Seçim: ")

            if sec == "1":
                t = random.randint(1,3)
                if t == 1: n = VeriPaketi()
                elif t == 2: n = KaranlikMadde()
                else: n = AntiMadde()

                n.ID = yeni_id()
                n.Stabilite = 100

                envanter.append(n)
                print(n.ID, "eklendi.")

            elif sec == "2":
                for x in envanter:
                    print(x.DurumBilgisi())

            elif sec == "3":
                idd = input("ID: ")
                for x in envanter:
                    if x.ID == idd:
                        x.AnalizEt()

            elif sec == "4":
                idd = input("ID: ")
                for x in envanter:
                    if x.ID == idd:
                        if isinstance(x, IKritik):
                            x.AcilDurumSogutmasi()
                        else:
                            print("Bu nesne soğutulamaz!")

            elif sec == "5":
                break

    except KuantumCokusuException as ex:
        print("SİSTEM ÇÖKTÜ! TAHLİYE BAŞLATILIYOR...")
        print(ex)

if __name__ == "__main__":
    main()
