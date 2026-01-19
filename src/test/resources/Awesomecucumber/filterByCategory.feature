Feature: Browse by category
  As Askhomdcha customer

  Scenario Outline: Filter By category option
    Given I'm on the Store page
    When I filter product by category "<product_category>"
    Then I should only see product "<product_category>" filtered
    Examples:
      | product_category |
      |Men               |
      |Accessories       |
      |Men's Jeans       |
      |Women             |