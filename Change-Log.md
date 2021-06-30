# Cloudera Manager 5.1.0

* [Added password parameters](Service-Descriptor-Language-Reference#parameterTypes)
* [Added support for sensitive parameters](Service-Descriptor-Language-Reference#parameters)

# Cloudera Manager 5.2.0

* [Added additionalConfigs to generators](Service-Descriptor-Language-Reference#generators)
* [Added ssl server](Service-Descriptor-Language-Reference#sslServer)
* [Added ssl client](Service-Descriptor-Language-Reference#sslClient)
* [Added support for kerberos principals for roles](Service-Descriptor-Language-Reference#kerberosPrincipals)
* [Added support for emitting kerberos principals in configuration files](Service-Descriptor-Language-Reference#kerberosPrincipalConfigEntry)
* [Added uniqueIdParameters](Service-Descriptor-Language-Reference#uniqueidparameters)
* [Added providesKms](Service-Descriptor-Language-Reference#provideskms)

# Cloudera Manager 5.4.0

* [Added support for logging to gateways](Service-Descriptor-Language-Reference#logging)
* [Added support for logback as a first-class logging type](Service-Descriptor-Language-Reference#-loggingtype)
* [Added initial support for service monitoring](Service-Monitoring-Descriptor-Language-Reference#-metrics)
* [Fixed documentation for "modifiable" parameter in logging descriptor](Service-Descriptor-Language-Reference#logging)
* [Changed semantic of csdName](CSD-Developer-Tricks-and-Tools#using-a-csd-directory)
* [Added CDH compatibility minor version support](Service-Descriptor-Language-Reference#compatibility)
* [Added initType to string parameter](Service-Descriptor-Language-Reference#parameters)
* [Added "principal" substitution variable and updated "user" substitution variable to evaluate properly in single user mode](Service-Descriptor-Language-Reference#substitutions)

# Cloudera Manager 5.5.0

* [Added support for encrypting passwords through Hadoop credentials or alt scripts](Service-Descriptor-Language-Reference#-type)
* [Added support for placementRules](Service-Descriptor-Language-Reference#placementrules)
* [Added support for PEM format, custom config names, and script-based passwords to sslServer](Service-Descriptor-Language-Reference#-sslserver) and [sslClient](Service-Descriptor-Language-Reference#-sslclient). All auto-generated SSL parameters are now configurable in an Add Service wizard.
* [Added support for glog logging](Service-Descriptor-Language-Reference#logging)
* [Added support for refreshable and gflags config files](Service-Descriptor-Language-Reference#generators)
* [Added CsdConfigEntryType](Service-Descriptor-Language-Reference#csdConfigEntryType). This can be used to add Kerberos Auth-to-Local Rules.
* [Added support for Rolling Restart](Service-Descriptor-Language-Reference#rollingRestart)
* [Added new parcel suffix (for EL7) now supported](Parcel-distro-suffixes#possible-distro-suffixes)

# Cloudera Manager 5.7.0

* [Added ability to mark roles as JVM Based](Service-Descriptor-Language-Reference#-jvmbased)
* [Added ZK_PRINCIPAL_NAME environment variable](Control-Scripts#special-environment-variables)

# Cloudera Manager 5.8.0

* [Added soft min/max instances to role topology descriptor](Service-Descriptor-Language-Reference#-topology)

# Cloudera Manager 5.11.1

* [Added graceful role stop](Service-Descriptor-Language-Reference#stoprunner-1)

# Cloudera Manager 5.13.0

* [Placement Rules must be unique, new rule alwaysWithAny](Service-Descriptor-Language-Reference#placementrules)

# Cloudera Manager 5.14.0

* [Only newest version of CSD will be considered](Service-Descriptor-Language-Reference#version)
* [New topology field requiresOddNumberOfInstances](Service-Descriptor-Language-Reference#-topology)

# Cloudera Manager 6.0.0

* [New parcel field additionalRepoUrls](Service-Descriptor-Language-Reference#parcel)
* [New parameter field invalidValues](Service-Descriptor-Language-Reference#-parameters)