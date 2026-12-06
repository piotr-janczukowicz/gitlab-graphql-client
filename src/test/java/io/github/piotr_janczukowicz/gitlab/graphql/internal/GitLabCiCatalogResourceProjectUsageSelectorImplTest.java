package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentUsageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceProjectUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"componentsUsed\":[{\"lastUsedDate\": \"2024-05-01\"}]" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceProjectUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.componentsUsed(GitLabCiCatalogResourceComponentUsageDetailSelector::lastUsedDate));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceProjectUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceProjectUsageSelectorImpl::new,
                GitLabCiCatalogResourceProjectUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(LocalDate.of(2024, 5, 1)), 1.5);
    }
}
