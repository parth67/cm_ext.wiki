# Cloudera Manager Extensions

Cloudera Manager is a powerful tool for managing CDH services and the clusters they run on. Through the use of Cloudera Manager extensibility mechanisms, it is possible to use Cloudera Manager to manage non-Cloudera provided services alongside CDH services, and deploy plugins and extensions for any such managed services.

Before reading about Cloudera Manager extensibility, or developing your own extensions, you should be familiar with the [basic operating principles of Cloudera Manager](https://blog.cloudera.com/how-does-cloudera-manager-work/).

# What is extensible about Cloudera Manager?

At the highest level, Cloudera Manager concerns itself with managing the lifecycle of various services running on a cluster. This can be broken down into two primary areas:
* Managing the deployment of the program/data files required for a service to run
* Managing and monitoring the configuration and running of those services

Accordingly, Cloudera Manager provides two extensibility mechanisms, addressing these two areas. Depending on your goals, you can extend Cloudera Manager using one or both mechanisms.

## Parcels: Deploying services

* [[Parcels: What and Why?]]
* [[Why you should use Parcels]]
* [[The Parcel Format]]
* [[Building a Parcel]]
* [[The Parcel Repository Format]]

## CSD: Managing and monitoring services

* [Overview](wiki/CSD-Overview)
* [[CSD Primer]]
* [Administration](wiki/Administration-of-CSDs)
* [[The Structure of a CSD]]
* [[Control Scripts]]
* [[Service Descriptor Language Reference]]
* [[Resource Management Support for CSDs]]
* [[Monitoring Support for CSDs]]
* [[CSD Upgrade Process]]
* [[Configuring Kerberos Principals]]
* [Developer Tricks and Tools](wiki/CSD-Developer-Tricks-and-Tools)
* [More CSD Examples](https://github.com/cloudera/cm_csds)