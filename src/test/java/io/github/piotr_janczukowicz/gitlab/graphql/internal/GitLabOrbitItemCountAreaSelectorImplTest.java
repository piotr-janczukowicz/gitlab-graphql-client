package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemTypeCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitItemCountAreaSelectorImplTest {

    private static final String RESPONSE = "{" + "\"itemTypes\":[{\"count\": \"1\"}]" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitItemCountAreaSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.itemTypes(GitLabOrbitItemTypeCountSelector::count));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitItemCountAreaSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitItemCountAreaSelectorImpl::new,
                GitLabOrbitItemCountAreaSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(BigInteger.ONE), "x");
    }
}
