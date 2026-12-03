# STREAM

**Show with vision**

Android Auto / STREAM — one shared core for projection to the original car screen through Baidu CarLife.

## System Architecture V2.1

The diagram defines the proposed target architecture, not an implementation or vehicle compatibility claim.

```mermaid
flowchart TD
    subgraph PHONE["ANDROID PHONE"]
        direction LR
        AA["Android Auto"]
        ST["STREAM"]
    end
    subgraph SMART["SMART CONTROL LAYER"]
        direction TB
        subgraph S1[" "]
            direction LR
            SD["Screen Discovery"]
            CA["Capability Analyzer"]
        end
        subgraph S2[" "]
            direction LR
            AC["Auto Configuration"]
            DO["Dynamic Optimization"]
        end
        VS["Verified Settings"]
    end
    subgraph CORE["CORE"]
        direction TB
        subgraph C1[" "]
            direction LR
            VE["Video Engine"]
            BE["Bridge Engine"]
        end
        subgraph C2[" "]
            direction LR
            TE["Touch Engine"]
            AE["Audio Engine"]
        end
        subgraph C3[" "]
            direction LR
            PE["Protocol Engine"]
            SE["Session Engine"]
        end
        subgraph C4[" "]
            direction LR
            DI["Diagnostics"]
            CP["Car Profiles"]
        end
        subgraph C5[" "]
            direction LR
            AD["Adaptive Display"]
            TR["Transport Engine"]
        end
    end
    CL["Baidu CarLife Protocol"]
    subgraph LINK[" "]
        direction LR
        USB["USB AOA"]
        WIFI["Wi-Fi"]
    end
    CAR["ORIGINAL CAR SCREEN"]
    PHONE <--> SMART
    SMART <--> CORE
    CORE <--> CL
    CL <--> USB
    CL <--> WIFI
    USB <--> CAR
    WIFI <--> CAR
```

## Operating Modes

| Mode | Responsibility |
| --- | --- |
| Android Auto | Authorized Android Auto projection using the shared core. |
| STREAM | Independent application presentation using the shared core within Android platform capabilities. |

## Smart Control Layer

| Component | Responsibility |
| --- | --- |
| Screen Discovery | Detect receiver identity, resolution, orientation and available viewport. |
| Capability Analyzer | Identify common supported phone, receiver and connection capabilities. |
| Auto Configuration | Select compatible initial settings and validated fallbacks. |
| Dynamic Optimization | Adapt supported video settings to measured performance, bandwidth and thermal conditions. |
| Verified Settings | Distinguish requested, supported, applied and measured settings. |

## Core

| Component | Responsibility |
| --- | --- |
| Video Engine | Frame processing, encoding and video delivery. |
| Bridge Engine | Coordinate operating modes, shared engines, events and state. |
| Touch Engine | Map authorized touch events to the active viewport. |
| Audio Engine | Audio routing, microphone handling and synchronization where supported. |
| Protocol Engine | Baidu CarLife message encoding, decoding, validation and negotiation. |
| Session Engine | Session lifecycle, bounded retries, reconnection and supported recovery. |
| Diagnostics | Connection, performance and error measurements. |
| Car Profiles | Local, versioned receiver compatibility profiles. |
| Adaptive Display | Adapt orientation, aspect ratio and available display area. |
| Transport Engine | Common USB AOA and compatible Wi-Fi interfaces, bounded queues and deterministic cleanup. |

## Connection

**Baidu CarLife Protocol → USB AOA / Wi-Fi → Original Car Screen**

USB AOA and Wi-Fi are alternative transport options, subject to receiver support. The smart control layer coordinates the core; it is not an additional media-processing hop. Projection remains within the negotiated viewport and platform permissions.

## Architecture Summary

| Item | Count |
| --- | ---: |
| Operating modes | 2 |
| Smart control components | 5 |
| Core components | 10 |
| Total functional components | 15 |
| Transport options | 2 |

## Engineering References

- [HeadSwap](https://github.com/YegorkaPomidorka/headswap) — reference for CarLife bridging, transport and media processing.
- [DRIVELINK](https://github.com/hp8crn9vmd-code/DRIVELINK) — reference for capability discovery, adaptive display, verified settings and recovery.

STREAM incorporates the original HeadSwap source snapshot at commit 248db6baedcf70531115d5008d04598f4f74d402, with subsequent branding changes. HeadSwap is by Yegor (YegorkaPomidorka), copyright and source notices remain applicable. See [LICENSE](LICENSE) (GNU GPL v3.0) and original file-level notices. DRIVELINK remains an engineering reference. Implementation, build status and physical vehicle compatibility require separate verification.
