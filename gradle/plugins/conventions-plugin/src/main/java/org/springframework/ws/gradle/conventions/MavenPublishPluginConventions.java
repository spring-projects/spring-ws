/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.gradle.conventions;

import org.gradle.api.Project;
import org.gradle.api.artifacts.ConfigurationContainer;
import org.gradle.api.component.AdhocComponentWithVariants;
import org.gradle.api.component.ConfigurationVariantDetails;
import org.gradle.api.plugins.JavaPlatformPlugin;
import org.gradle.api.plugins.JavaPlugin;
import org.gradle.api.plugins.JavaTestFixturesPlugin;
import org.gradle.api.publish.PublishingExtension;
import org.gradle.api.publish.maven.MavenPomDeveloperSpec;
import org.gradle.api.publish.maven.MavenPomIssueManagement;
import org.gradle.api.publish.maven.MavenPomLicenseSpec;
import org.gradle.api.publish.maven.MavenPomOrganization;
import org.gradle.api.publish.maven.MavenPomScm;
import org.gradle.api.publish.maven.MavenPublication;
import org.gradle.api.publish.maven.plugins.MavenPublishPlugin;
import org.gradle.api.publish.tasks.GenerateModuleMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ws.gradle.conventions.build.BuildSettings;
import org.springframework.ws.gradle.conventions.build.BuildType;

/**
 * Conventions for the {@link MavenPublishPlugin}.
 *
 * @author Andy Wilkinson
 */
class MavenPublishPluginConventions {

	private static final Logger logger = LoggerFactory.getLogger(MavenPublishPluginConventions.class);

	void apply(Project project) {
		PublishingExtension publishing = project.getExtensions().getByType(PublishingExtension.class);
		configureRepositories(project, publishing);
		project.getPlugins().withType(JavaPlugin.class).all((javaPlugin) -> {
			publishing.getPublications().create("maven", MavenPublication.class, (publication) -> {
				publication.from(project.getComponents().getByName("java"));
				publication.versionMapping((strategy) -> {
					strategy.usage("java-api",
							(variantStrategy) -> variantStrategy.fromResolutionOf("runtimeClasspath"));
					strategy.usage("java-runtime", (variantStrategy) -> variantStrategy.fromResolutionResult());
				});
				configure(project, publication);
			});
		});
		project.getPlugins().withType(JavaPlatformPlugin.class).all((javaPlatformPlugin) -> {
			publishing.getPublications().create("maven", MavenPublication.class, (publication) -> {
				publication.from(project.getComponents().getByName("javaPlatform"));
				configure(project, publication);
			});
		});
		project.getPlugins()
			.withType(JavaTestFixturesPlugin.class, (testFixtures) -> disableTextFixturesPublishing(project));
	}

	private void disableTextFixturesPublishing(Project project) {
		ConfigurationContainer configurations = project.getConfigurations();
		AdhocComponentWithVariants javaComponent = (AdhocComponentWithVariants) project.getComponents()
			.getByName("java");
		javaComponent.withVariantsFromConfiguration(configurations.getByName("testFixturesApiElements"),
				ConfigurationVariantDetails::skip);
		javaComponent.withVariantsFromConfiguration(configurations.getByName("testFixturesRuntimeElements"),
				ConfigurationVariantDetails::skip);
	}

	void configureRepositories(Project project, PublishingExtension publishing) {
		Object deploymentRepository = project.findProperty("deploymentRepository");
		if (deploymentRepository != null) {
			publishing.getRepositories().maven((maven) -> {
				maven.setName("deployment");
				maven.setUrl(deploymentRepository);
			});
		}
	}

	void configure(Project project, MavenPublication mavenPublication) {
		project.getTasks().withType(GenerateModuleMetadata.class, (generate) -> generate.setEnabled(false));
	}

}
