/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.ws.gradle.conventions;

import io.spring.gradle.conventions.legal.LegalConventionsPlugin;
import io.spring.gradle.conventions.pom.PomConventionsPlugin;
import io.spring.gradle.nullability.NullabilityPlugin;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.plugins.JavaBasePlugin;
import org.gradle.api.plugins.JavaPlugin;
import org.gradle.api.publish.maven.plugins.MavenPublishPlugin;

/**
 * {@link Plugin} to apply conventions to a {@link Project} by reacting to its plugins and
 * configuring them.
 *
 * @author Andy Wilkinson
 */
public class ConventionsPlugin implements Plugin<Project> {

	@Override
	public void apply(Project project) {
		project.setGroup("org.springframework.ws");
		project.getPlugins().withType(JavaBasePlugin.class).all((plugin) -> {
			new JavaBasePluginConventions().apply(project);
			new CheckstyleConventions().apply(project);
		});
		project.getPlugins().withType(JavaPlugin.class).all((plugin) -> {
			project.getPlugins().apply(NullabilityPlugin.class);
			new JavaPluginConventions().apply(project);
		});
		project.getPlugins().withType(MavenPublishPlugin.class).all((plugin) -> {
			project.getPlugins().apply(LegalConventionsPlugin.class);
			project.getPlugins().apply(PomConventionsPlugin.class);
			new MavenPublishPluginConventions().apply(project);
		});
	}

}
