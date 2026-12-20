 package com.emard;

 import software.amazon.awscdk.App;
 import software.amazon.awscdk.assertions.Match;
 import software.amazon.awscdk.assertions.Template;

 import java.util.Map;

 import org.junit.jupiter.api.Test;

 public class BucketTest {

     @Test
     public void testStack()  {
         // 1. Arrange : Créer une App CDK et instancier la Stack
         App app = new App();
         BucketStack stack = new BucketStack(app, "TestBucketStack");

         // 2. Act : Synthétiser la Stack en template CloudFormation
         Template template = Template.fromStack(stack);

         // 3. Assert : Vérifications

         // Vérifier qu'il y a exactement 1 ressource de type S3 Bucket
         template.resourceCountIs("AWS::S3::Bucket", 1);

         // Vérifier le nom du bucket
         template.hasResourceProperties("AWS::S3::Bucket", Map.of(
                 "BucketName", "testdemo201226"
         ));

         // Vérifier que le versioning n'est pas activé
         // Note : Dans CDK, .versioned(false) ne génère pas la propriété VersioningConfiguration
         template.hasResourceProperties("AWS::S3::Bucket", Map.of(
                 "VersioningConfiguration", Match.absent()
         ));

         // Vérifier l'existence et la structure de l'Output CloudFormation
         template.hasOutput("outputbucket", Map.of(
                 "Value", Map.of(
                         "Ref", Match.stringLikeRegexp("demobucket1.*")
                 )
         ));
     }
 }
