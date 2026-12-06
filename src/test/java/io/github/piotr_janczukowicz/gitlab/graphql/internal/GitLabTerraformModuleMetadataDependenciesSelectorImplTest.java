package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataDependencySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTerraformModuleMetadataDependenciesSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"modules\":[{\"name\": \"x\"}]" + "," + "\"providers\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(
            final GitLabTerraformModuleMetadataDependenciesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.modules(GitLabTerraformModuleMetadataDependencySelector::name));
        values.add(selector.providers(GitLabTerraformModuleMetadataDependencySelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTerraformModuleMetadataDependenciesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTerraformModuleMetadataDependenciesSelectorImpl::new,
                GitLabTerraformModuleMetadataDependenciesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
