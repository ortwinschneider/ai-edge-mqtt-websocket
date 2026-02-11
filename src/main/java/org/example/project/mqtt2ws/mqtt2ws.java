package org.example.project.mqtt2ws;

import org.apache.camel.builder.RouteBuilder;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class mqtt2ws extends RouteBuilder {

    @ConfigProperty(name = "mqtt.broker.url")
    String mqttBrokerUrl;

    @Override
    public void configure() throws Exception {
        
        from("vertx-websocket:0.0.0.0:8080/battery/metrics/")
            .log("Got WebSocket message ${body}")
            .to("vertx-websocket:0.0.0.0:8080/battery/metrics/?sendToAll=true");

        fromF("paho:/ev/bms/#?brokerUrl=%s", mqttBrokerUrl)
        //from("paho:/ev/bms/#?brokerUrl=tcp://mqtt-broker-all-0-svc.battery-simulation.svc.cluster.local:61616")
            .convertBodyTo(String.class)
			.log("Publishing battery metric ${body}") 
            //.setHeader("Content-Type", simple("application/json"))
            .to("vertx-websocket:0.0.0.0:8080/battery/metrics/?sendToAll=true");
    }
}
