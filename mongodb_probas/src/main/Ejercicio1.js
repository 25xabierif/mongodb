{
    "mediciones"
    [
        {
            "sensorId":1,
            "fecha": new Date("2026-01-22"),
            "tipo (“temp”,“hum”)": "temp",
            "valor":8,
            "ubicacion":"O Barro"
        },
        {
            "sensorId":2,
            "ts":new Date("2026-01-12"),
            "tipo (“temp”,“hum”)": "temp",
            "valor":6,
            "ubicacion":"O Barro"
        },
        {
            "sensorId":3,
            "ts":new Date("2026-01-23"),
            "tipo (“temp”,“hum”)": "hum",
            "valor":167,
            "ubicacion":"O Barro"
        }
    ]

}

//Exercicios ->
// use domotica
// db.createCollection("mediciones")
//Ex1 Insertar 3 mediciones con fechas distintas:
db.mediciones.insertMany([
        {
            "sensorId":1,
            "fecha": new Date("2026-01-22"),
            "tipo (“temp”,“hum”)": "temp",
            "valor":8,
            "ubicacion":"O Barro"
        },
        {
            "sensorId":2,
            "ts":new Date("2026-01-12"),
            "tipo (“temp”,“hum”)": "temp",
            "valor":6,
            "ubicacion":"O Barro"
        },
        {
            "sensorId":4,
            "ts":new Date("2026-02-8"),
            "tipo (“temp”,“hum”)": "hum",
            "valor":200,
            "ubicacion":"O Barro"
        }
    ])

//Ex2 Consultar por sensorId y ranto ts (últimas 24h)
db.mediciones.find(
    {ts:{$gte:new Date(Date.now() -24*60*60*1000)}},
    {sensorId:1, ts:1}
)
db.mediciones.find({$and:[
    {sensorId:3},
    {ts:{
        $gte: new Date(Date.now() - 24 * 60 * 60 * 1000)
    }}
]})

//Ex3 Consultar mediciones por encima de umbral
db.mediciones.find(
    {valor:{$gt:6}}
)

//Ex4 Corregir mediciones erróneas
db.mediciones.updateMany(
    {ubicacion:"O Barro"},
    {$set: {valor:15}}
)

//Ex5 Eliminar mediciones anteriores a una fecha
db.mediciones.deleteMany(
    {ts:{$lt: new Date("2026-02-10")}}
)

