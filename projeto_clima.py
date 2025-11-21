import matplotlib.pyplot as plt

Meses = ["janeiro", "fevereiro", "março", "abril", "maio", "junho",
         "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"]


def carregar_dados(caminho):
    dados = []
    with open(caminho, "r", encoding="utf-8") as arq:
        arq.readline()
        for linha in arq:
            partes = linha.strip().split(",")
            if len(partes) != 8:
                continue

            data = partes[0]  # DD/MM/AAAA
            chuva = float(partes[1])
            tmax = float(partes[2])
            tmin = float(partes[3])
            umidade = float(partes[6])
            vento = float(partes[7])

            dados.append({
                "data": data,
                "dia": int(data[:2]),
                "mes": int(data[3:5]),
                "ano": int(data[6:10]),
                "chuva": chuva,
                "tmax": tmax,
                "tmin": tmin,
                "umidade": umidade,
                "vento": vento
            })
    return dados


def visualizar_dados(dados, mes_ini, ano_ini, mes_fim, ano_fim, modo):
    print("\n=== RESULTADOS ===")
    for r in dados:
        if (r["ano"] > ano_ini or (r["ano"] == ano_ini and r["mes"] >= mes_ini)) and \
           (r["ano"] < ano_fim or (r["ano"] == ano_fim and r["mes"] <= mes_fim)):

            if modo == 1:
                print(r)
            elif modo == 2:
                print(r["data"], "- Precipitação:", r["chuva"])
            elif modo == 3:
                print(r["data"], "- Tmax:", r["tmax"], "Tmin:", r["tmin"])
            elif modo == 4:
                print(r["data"], "- Umidade:", r["umidade"], "- Vento:", r["vento"])


def mes_mais_chuvoso(dados):
    chuva_por_mes = {}  # chave: MM/AAAA

    for r in dados:
        chave = f"{r['mes']:02d}/{r['ano']}"
        chuva_por_mes[chave] = chuva_por_mes.get(chave, 0) + r["chuva"]

    if not chuva_por_mes:
        return None, 0

    maior = max(chuva_por_mes, key=chuva_por_mes.get)
    return maior, chuva_por_mes[maior]


def medias_tmin_11_anos(dados, mes):
    medias = {}

    for ano in range(2006, 2017):
        temps = [r["tmin"] for r in dados if r["mes"] == mes and r["ano"] == ano]
        if temps:
            chave = f"{Meses[mes-1]} {ano}"
            medias[chave] = sum(temps) / len(temps)

    return medias


def grafico_medias(dicionario):
    anos = list(dicionario.keys())
    valores = list(dicionario.values())
    plt.figure(figsize=(9, 5))
    plt.bar(anos, valores)
    plt.title("Médias da Temperatura Mínima (2006–2016)")
    plt.ylabel("Temperatura (°C)")
    plt.xlabel("Ano")
    plt.xticks(rotation=45)
    plt.tight_layout()
    plt.show()


def media_geral_medias(dic):
    if not dic:
        return 0
    return sum(dic.values()) / len(dic)


if __name__ == "__main__":
    dados = carregar_dados("Anexo_Arquivo_Dados_Projeto_Logica_e_programacao_de_computadores.csv")

    print("Arquivo carregado com sucesso!")

    mes_ini = int(input("Mês inicial: "))
    ano_ini = int(input("Ano inicial (ex: 1961): "))
    mes_fim = int(input("Mês final: "))
    ano_fim = int(input("Ano final (ex: 2016): "))

    print("\n1 = todos | 2 = chuva | 3 = temperaturas | 4 = umidade/vento")
    modo = int(input("Informe o modo de visualização: "))
    visualizar_dados(dados, mes_ini, ano_ini, mes_fim, ano_fim, modo)

    mes_chuvoso, chuva_max = mes_mais_chuvoso(dados)
    print("\nMês mais chuvoso:", mes_chuvoso, "com", round(chuva_max, 2), "mm")

    mes_user = int(input("\nInforme um mês (1-12) para calcular a média da Tmin de 2006 a 2016: "))
    medias = medias_tmin_11_anos(dados, mes_user)

    for k, v in medias.items():
        print(k, "=", round(v, 2))

    grafico_medias(medias)

    print("\nMédia geral do período:", round(media_geral_medias(medias), 2), "°C")
