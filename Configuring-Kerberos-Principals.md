It is possible to customize the kerberos principals to use in a CSD service.
For an example see also the CSD descriptor for Accumulo.

+ Define the value for `${principal}`; this is done by adding the _principal_ field in _runAs_ (top-level)
+ Within the _roles_ definitions: add in the role definition _kerberosPrincipals_ ([[Kerberos Principals docs|Service-Descriptor-Language-Reference#kerberosprincipals]])
+ In a role with kerberos principals, configure in its _configWriter_ the _generators_ by adding _kerberosPrincipal_ as needed: this will generate the desired property containing the principal

This is an extract of the Accumulo CSD showing just the relevant parts mentioned above
```
{
  "name" : "ACCUMULO"
  ...
  "runAs" : {
    "user" : "accumulo",
    "group" : "accumulo",
    "principal" : "accumulo"
  }
  ...
  "roles" : [
    {
      "name" : "ACCUMULO_MASTER",
      ...
      "kerberosPrincipals" : [
        {"name" : "accumulo_principal", "primary" : "${principal}", "instance" : "${host}"}
      ],
      "configWriter" : {
        "generators" : [
          {
            "filename" : "accumulo-site.xml",
            "configFormat" : "hadoop_xml",
            "kerberosPrincipals" : [
              { "principalName" : "accumulo_principal", "propertyName" : "general.kerberos.principal", "instanceWildcard" : "_HOST"}
            ],
            "includedParams" : ["accumulo_instance_secret", "accumulo_hdfs_dir", "master_port_client", "monitor_port_client", "tserver_port_client", "table_file_replication"]
          }
        ]
  }, 
  .... ]
```