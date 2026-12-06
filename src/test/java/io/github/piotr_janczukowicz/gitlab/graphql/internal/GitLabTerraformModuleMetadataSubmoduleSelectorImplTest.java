package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataInputSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataOutputSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformModuleMetadataSubmoduleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dependencies\":{\"modules\": [{\"name\": \"x\"}]}" + "," + "\"inputs\":[{\"default\": \"x\"}]"
                    + "," + "\"name\":\"x\"" + "," + "\"outputs\":[{\"description\": \"x\"}]" + "," + "\"readme\":\"x\""
                    + "," + "\"readmeHtml\":\"x\"" + "," + "\"resources\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabTerraformModuleMetadataSubmoduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.dependencies(child -> child.modules(GitLabTerraformModuleMetadataDependencySelector::name)));
        values.add(selector.inputs(GitLabTerraformModuleMetadataInputSelector::defaultValue));
        values.add(selector.name());
        values.add(selector.outputs(GitLabTerraformModuleMetadataOutputSelector::description));
        values.add(selector.readme());
        values.add(selector.readmeHtml());
        values.add(selector.resources());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformModuleMetadataSubmoduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformModuleMetadataSubmoduleSelectorImpl::new,
                GitLabTerraformModuleMetadataSubmoduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), "x", List.of("x"), "x", "x", List.of("x"));
    }
}
